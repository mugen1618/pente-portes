package com.grounding.app;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;

public class MainActivity extends Activity {
  @Override protected void onCreate(Bundle b) {
    super.onCreate(b);
    WebView w = new WebView(this);
    w.getSettings().setJavaScriptEnabled(true);
    w.getSettings().setSaveFormData(false);
    setContentView(w);
    w.loadUrl("file:///android_asset/index.html");
  }
}
