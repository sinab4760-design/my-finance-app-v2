package com.myfinance.app;

import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebSettings;
import android.webkit.WebChromeClient;

public class MainActivity extends Activity {
  private WebView view;
  @Override public void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    view = new WebView(this);
    view.setWebViewClient(new WebViewClient());
    view.setWebChromeClient(new WebChromeClient());
    WebSettings s = view.getSettings();
    s.setJavaScriptEnabled(true);
    s.setDomStorageEnabled(true);
    s.setAllowFileAccess(false);
    s.setAllowContentAccess(false);
    s.setJavaScriptCanOpenWindowsAutomatically(false);
    view.loadUrl("file:///android_asset/index.html");
    setContentView(view);
  }
  @Override public void onBackPressed() { if(view.canGoBack()) view.goBack(); else super.onBackPressed(); }
  @Override protected void onDestroy() { view.destroy(); super.onDestroy(); }
}
