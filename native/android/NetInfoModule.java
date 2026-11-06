// NetInfoModule.java — the Android module behind canopy/net-info (module "NetInfo").
//
// A JniModule("NetInfo") capability: __canopy_call("NetInfo", method, …)
// routes to invoke() here. canopy-native autolinks it from this package's native.json.
//
// Wire contract (must match src/NetInfo.can):
//   status {} -> {"connected":<bool>,"kind":"<string>"}   kind ∈ wifi|cellular|ethernet|none
//
// Reading connectivity is a fast, thread-safe ConnectivityManager query — resolve SYNCHRONOUSLY
// inside invoke (no main-looper hop needed). Requires android.permission.ACCESS_NETWORK_STATE.
package com.canopyhost.modules;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;

import com.canopyhost.ModuleReply;
import com.canopyhost.MainActivity;

import org.json.JSONObject;

public final class NetInfoModule {

  public static void invoke(String method, String argsJson, String callId) {
    try {
      JSONObject args = new JSONObject(argsJson == null || argsJson.isEmpty() ? "{}" : argsJson);
      switch (method) {
        case "status": {
          boolean connected = false;
          String kind = "none";
          Context ctx = MainActivity.appContext();
          if (ctx != null) {
            ConnectivityManager cm =
                (ConnectivityManager) ctx.getSystemService(Context.CONNECTIVITY_SERVICE);
            if (cm != null) {
              Network n = cm.getActiveNetwork();
              NetworkCapabilities c = (n == null) ? null : cm.getNetworkCapabilities(n);
              if (c != null) {
                connected = c.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET);
                if (c.hasTransport(NetworkCapabilities.TRANSPORT_WIFI)) {
                  kind = "wifi";
                } else if (c.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR)) {
                  kind = "cellular";
                } else if (c.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET)) {
                  kind = "ethernet";
                }
              }
            }
          }
          JSONObject out = new JSONObject();
          out.put("connected", connected);
          out.put("kind", kind);
          android.util.Log.i("Canopy",
              "NetInfo.status connected=" + connected + " kind=" + kind + " — generated capability ran");
          ModuleReply.ok(callId, out.toString());
          break;
        }
        default:
          ModuleReply.err(callId, "module_not_found", "NetInfo." + method);
      }
    } catch (Throwable t) {
      ModuleReply.err(callId, t);
    }
  }

  private NetInfoModule() {}
}
