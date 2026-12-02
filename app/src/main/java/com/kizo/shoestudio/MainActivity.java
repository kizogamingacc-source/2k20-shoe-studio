package com.kizo.shoestudio;
import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebSettings;
import android.webkit.ValueCallback;
import android.webkit.JavascriptInterface;
import android.content.Intent;
import android.net.Uri;
import android.util.Base64;
import android.view.View;
import java.io.OutputStream;

public class MainActivity extends Activity {
  private WebView web; private ValueCallback<Uri[]> upload; private byte[] pendingBytes;
  private static final int PICK_FILE=42, SAVE_FILE=43;
  @Override public void onCreate(Bundle b){super.onCreate(b); web=new WebView(this); web.setLayerType(View.LAYER_TYPE_SOFTWARE,null); web.setBackgroundColor(android.graphics.Color.rgb(8,13,22)); setContentView(web); WebSettings s=web.getSettings(); s.setJavaScriptEnabled(true); s.setDomStorageEnabled(true); web.addJavascriptInterface(new FileBridge(),"AndroidFiles"); web.setWebChromeClient(new WebChromeClient(){
    @Override public boolean onShowFileChooser(WebView v, ValueCallback<Uri[]> cb, FileChooserParams p){ if(upload!=null) upload.onReceiveValue(null); upload=cb; Intent i=new Intent(Intent.ACTION_OPEN_DOCUMENT); i.addCategory(Intent.CATEGORY_OPENABLE); i.setType("*/*"); startActivityForResult(i,PICK_FILE); return true; }
  }); web.loadUrl("file:///android_asset/index.html"); }
  private class FileBridge { @JavascriptInterface public void save(String name,String base64){ try { pendingBytes=Base64.decode(base64,Base64.DEFAULT); Intent i=new Intent(Intent.ACTION_CREATE_DOCUMENT); i.addCategory(Intent.CATEGORY_OPENABLE); i.setType("application/octet-stream"); i.putExtra(Intent.EXTRA_TITLE,name); startActivityForResult(i,SAVE_FILE); } catch(Exception e){} } }
  @Override protected void onActivityResult(int r,int c,Intent d){super.onActivityResult(r,c,d); if(r==PICK_FILE&&upload!=null){Uri[] a=(c==RESULT_OK&&d!=null&&d.getData()!=null)?new Uri[]{d.getData()}:null; upload.onReceiveValue(a); upload=null;} else if(r==SAVE_FILE&&c==RESULT_OK&&d!=null&&d.getData()!=null&&pendingBytes!=null){try(OutputStream o=getContentResolver().openOutputStream(d.getData())){o.write(pendingBytes);}catch(Exception ignored){} pendingBytes=null;} }
  @Override public void onBackPressed(){if(web!=null&&web.canGoBack())web.goBack();else super.onBackPressed();}
}
