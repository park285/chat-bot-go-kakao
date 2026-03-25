package ry0;

import D2.b;
import L00.Z0;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Parcelable;
import android.webkit.MimeTypeMap;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.Toast;
import androidx.activity.result.ActivityResult;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.FileProvider;
import com.kakao.talk.core.exception.NonCrashLogException;
import iy0.s;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import q.a;
import q.c;
import r.j;
import r.k;
import ry0.C1064B;
import ry0.C1560c;
import ry0.EnumC3281b;

/* JADX INFO: renamed from: Ep.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CommerceChromeFileChooser.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001$B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J7\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0014\u0010\u000b\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0018\u00010\b2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0015J\u000f\u0010\u0018\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0018\u0010\u0012J\u000f\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001d\u0010\u001bJ\u000f\u0010\u001e\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001e\u0010\u001bJ\u0017\u0010 \u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\nH\u0002¢\u0006\u0004\b \u0010!J\u0019\u0010\"\u001a\u0004\u0018\u00010\n2\u0006\u0010\u001f\u001a\u00020\nH\u0002¢\u0006\u0004\b\"\u0010#R$\u0010&\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010)\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\"\u0010.\u001a\u0010\u0012\f\u0012\n +*\u0004\u0018\u00010\u00020\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00101\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u001c\u00106\u001a\b\u0012\u0004\u0012\u000203028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u001a\u0010<\u001a\u0002078\u0006X\u0086D¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u001c\u0010@\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u001c\u0010A\u001a\n\u0012\u0004\u0012\u000203\u0018\u00010=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010?R\u0016\u0010D\u001a\u0004\u0018\u00010\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bB\u0010C¨\u0006E"}, d2 = {"LEp/e;", "", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "<init>", "(Landroidx/appcompat/app/AppCompatActivity;)V", "Landroid/webkit/WebView;", "webView", "Landroid/webkit/ValueCallback;", "", "Landroid/net/Uri;", "filePathCallback", "Landroid/webkit/WebChromeClient$FileChooserParams;", "fileChooserParams", "", "s", "(Landroid/webkit/WebView;Landroid/webkit/ValueCallback;Landroid/webkit/WebChromeClient$FileChooserParams;)V", "r", "()V", "", "u", "()Z", "p", "o", "v", "Landroid/content/Intent;", "i", "()Landroid/content/Intent;", "h", "k", "j", "uri", "q", "(Landroid/net/Uri;)Z", "l", "(Landroid/net/Uri;)Landroid/net/Uri;", "a", "Landroid/webkit/ValueCallback;", "mFilePathCallback", "b", "Landroid/webkit/WebChromeClient$FileChooserParams;", "mFileChooserParams", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "c", "Ljava/lang/ref/WeakReference;", "_activityReference", "d", "Landroid/net/Uri;", "capturedMedia", "", "", "e", "Ljava/util/Set;", "mimeTypes", "", "f", "J", "n", "()J", "showChooserDelay", "Lq/c;", "g", "Lq/c;", "chooserLauncher", "permissionLauncher", "m", "()Landroidx/appcompat/app/AppCompatActivity;", "activityReference", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C0622e {
    public static final int j = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ValueCallback<Uri[]> mFilePathCallback;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public WebChromeClient.FileChooserParams mFileChooserParams;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final WeakReference<AppCompatActivity> _activityReference;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public Uri capturedMedia;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public Set<String> mimeTypes;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final long showChooserDelay;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final c<Intent> chooserLauncher;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final c<String> permissionLauncher;

    public C0622e(AppCompatActivity appCompatActivity) {
        Intrinsics.j(appCompatActivity, "activity");
        this._activityReference = new WeakReference<>(appCompatActivity);
        this.mimeTypes = new LinkedHashSet();
        this.showChooserDelay = 300L;
        AppCompatActivity appCompatActivityM = m();
        this.chooserLauncher = appCompatActivityM != null ? appCompatActivityM.registerForActivityResult(new k(), new a() { // from class: Ep.a
            public final void a(Object obj) throws IOException {
                C0622e.e(this.C, (ActivityResult) obj);
            }
        }) : null;
        AppCompatActivity appCompatActivityM2 = m();
        this.permissionLauncher = appCompatActivityM2 != null ? appCompatActivityM2.registerForActivityResult(new j(), new a() { // from class: Ep.b
            public final void a(Object obj) {
                C0622e.t(this.C, ((Boolean) obj).booleanValue());
            }
        }) : null;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void e(final ry0.C0622e r7, androidx.activity.result.ActivityResult r8) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C0622e.e(Ep.e, androidx.activity.result.ActivityResult):void");
    }

    public static final Unit f(List list, int i, Uri uri) {
        list.set(i, uri);
        return Unit.a;
    }

    public static final Unit g(C0622e c0622e) {
        ValueCallback<Uri[]> valueCallback = c0622e.mFilePathCallback;
        if (valueCallback == null) {
            return null;
        }
        valueCallback.onReceiveValue(null);
        return Unit.a;
    }

    public static final void t(C0622e c0622e, boolean z) {
        if (z) {
            c0622e.v();
            return;
        }
        if (c0622e.m() != null) {
            Toast.makeText((Context) c0622e.m(), 2132026438, 0).show();
        }
        ValueCallback<Uri[]> valueCallback = c0622e.mFilePathCallback;
        if (valueCallback != null) {
            valueCallback.onReceiveValue(null);
        }
        c0622e.mFilePathCallback = null;
    }

    public final Intent h() {
        return new Intent("android.media.action.VIDEO_CAPTURE");
    }

    public final Intent i() throws IOException {
        File fileCreateTempFile = File.createTempFile(String.valueOf(System.currentTimeMillis()), ".jpg", C1064B.a.v());
        AppCompatActivity appCompatActivityM = m();
        if (appCompatActivityM != null) {
            this.capturedMedia = FileProvider.h(appCompatActivityM, Z0.a.i(), fileCreateTempFile);
        }
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        intent.putExtra("output", this.capturedMedia);
        return intent;
    }

    public final Intent j() {
        Intent intent = new Intent("com.sec.android.app.myfiles.PICK_DATA");
        intent.addCategory("android.intent.category.DEFAULT");
        return intent;
    }

    public final Intent k() {
        return new Intent("android.provider.MediaStore.RECORD_SOUND");
    }

    public final Uri l(Uri uri) throws IOException {
        AppCompatActivity appCompatActivityM;
        String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(Dr.c.h(uri, null, 1, null));
        if (extensionFromMimeType == null || extensionFromMimeType.length() == 0 || (appCompatActivityM = m()) == null) {
            return null;
        }
        ContentResolver contentResolver = appCompatActivityM.getContentResolver();
        InputStream inputStreamOpenInputStream = contentResolver != null ? contentResolver.openInputStream(uri) : null;
        try {
            try {
                File fileI = C1064B.a.I(extensionFromMimeType);
                if (inputStreamOpenInputStream != null) {
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(fileI);
                        try {
                            ByteStreamsKt.b(inputStreamOpenInputStream, fileOutputStream, 0, 2, (Object) null);
                            CloseableKt.a(fileOutputStream, (Throwable) null);
                            CloseableKt.a(inputStreamOpenInputStream, (Throwable) null);
                        } finally {
                        }
                    } finally {
                    }
                }
                Uri uriH = FileProvider.h(appCompatActivityM, Z0.a.i(), fileI);
                if (inputStreamOpenInputStream != null) {
                    inputStreamOpenInputStream.close();
                }
                return uriH;
            } catch (Throwable th) {
                if (inputStreamOpenInputStream != null) {
                    inputStreamOpenInputStream.close();
                }
                throw th;
            }
        } catch (Exception e) {
            e.printStackTrace();
            C1560c.a.j().a(new NonCrashLogException("CommerceChromeFileChooser createTempMediaFile", e), "CommerceChromeFileChooser");
            if (inputStreamOpenInputStream != null) {
                inputStreamOpenInputStream.close();
            }
            return null;
        }
    }

    public final AppCompatActivity m() {
        return this._activityReference.get();
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final long getShowChooserDelay() {
        return this.showChooserDelay;
    }

    public final boolean o() {
        AppCompatActivity appCompatActivityM = m();
        return appCompatActivityM != null && b.checkSelfPermission(appCompatActivityM, "android.permission.RECORD_AUDIO") == 0;
    }

    public final boolean p() {
        AppCompatActivity appCompatActivityM = m();
        return appCompatActivityM != null && b.checkSelfPermission(appCompatActivityM, "android.permission.CAMERA") == 0;
    }

    public final boolean q(Uri uri) {
        String strH = Dr.c.h(uri, null, 1, null);
        if (strH != null) {
            return s.Y(strH, EnumC3281b.MIMETYPE_IMAGE, false, 2, (Object) null) || s.Y(strH, "video/", false, 2, (Object) null);
        }
        return false;
    }

    public final void r() {
        ValueCallback<Uri[]> valueCallback = this.mFilePathCallback;
        if (valueCallback != null) {
            valueCallback.onReceiveValue(null);
            this.mFilePathCallback = null;
        }
        this._activityReference.clear();
    }

    public final void s(WebView webView, ValueCallback<Uri[]> filePathCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        String[] acceptTypes;
        if (webView == null) {
            return;
        }
        ValueCallback<Uri[]> valueCallback = this.mFilePathCallback;
        if (valueCallback != null && valueCallback != null) {
            valueCallback.onReceiveValue(null);
        }
        this.mFilePathCallback = filePathCallback;
        this.mFileChooserParams = fileChooserParams;
        this.mimeTypes.clear();
        if (fileChooserParams != null && (acceptTypes = fileChooserParams.getAcceptTypes()) != null) {
            Set<String> set = this.mimeTypes;
            ArrayList arrayList = new ArrayList();
            for (String str : acceptTypes) {
                Intrinsics.g(str);
                if (str.length() > 0) {
                    arrayList.add(str);
                }
            }
            set.addAll(arrayList);
        }
        if (this.mimeTypes.isEmpty()) {
            this.mimeTypes.add("*/*");
        }
        v();
    }

    public final boolean u() {
        boolean z;
        if ((this.mimeTypes.contains("image/*") || this.mimeTypes.contains("video/*") || this.mimeTypes.contains("*/*")) && !p()) {
            c<String> cVar = this.permissionLauncher;
            if (cVar != null) {
                cVar.b("android.permission.CAMERA");
            }
            z = false;
        } else {
            z = true;
        }
        if ((!this.mimeTypes.contains("audio/*") && !this.mimeTypes.contains("*/*")) || o()) {
            return z;
        }
        c<String> cVar2 = this.permissionLauncher;
        if (cVar2 != null) {
            cVar2.b("android.permission.RECORD_AUDIO");
        }
        return false;
    }

    public final void v() {
        Intent intentCreateIntent;
        if (u()) {
            ArrayList arrayList = new ArrayList();
            if (this.mimeTypes.contains("image/*") || this.mimeTypes.contains("*/*")) {
                arrayList.add(i());
            }
            if (this.mimeTypes.contains("video/*") || this.mimeTypes.contains("*/*")) {
                arrayList.add(h());
            }
            if (this.mimeTypes.contains("audio/*") || this.mimeTypes.contains("*/*")) {
                arrayList.add(k());
            }
            if (this.mimeTypes.contains("*/*")) {
                arrayList.add(j());
            }
            if (arrayList.size() == 0) {
                ValueCallback<Uri[]> valueCallback = this.mFilePathCallback;
                if (valueCallback != null) {
                    valueCallback.onReceiveValue(null);
                }
                this.mFilePathCallback = null;
                return;
            }
            Intent intent = new Intent("android.intent.action.CHOOSER");
            intent.putExtra("android.intent.extra.INITIAL_INTENTS", (Parcelable[]) arrayList.toArray(new Intent[0]));
            WebChromeClient.FileChooserParams fileChooserParams = this.mFileChooserParams;
            if (fileChooserParams != null && (intentCreateIntent = fileChooserParams.createIntent()) != null) {
                intentCreateIntent.addCategory("android.intent.category.OPENABLE");
                intentCreateIntent.setType(CollectionsKt.joinToString$default(this.mimeTypes, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
                WebChromeClient.FileChooserParams fileChooserParams2 = this.mFileChooserParams;
                intentCreateIntent.putExtra("android.intent.extra.MIME_TYPES", fileChooserParams2 != null ? fileChooserParams2.getAcceptTypes() : null);
                intentCreateIntent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                intent.putExtra("android.intent.extra.INTENT", intentCreateIntent);
            }
            c<Intent> cVar = this.chooserLauncher;
            if (cVar != null) {
                cVar.b(intent);
            }
        }
    }
}
