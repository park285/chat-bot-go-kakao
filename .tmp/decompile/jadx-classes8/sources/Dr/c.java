package Dr;

import Dr.a;
import Fr.d;
import Gr.e;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import android.webkit.URLUtil;
import iy0.s;
import java.io.File;
import java.io.IOException;
import java.net.URLConnection;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import ry0.C1064B;

/* JADX INFO: compiled from: UriExt.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001aA\u0010\r\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e\u001a\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0000*\u00020\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001d\u0010\u0011\u001a\u0004\u0018\u00010\b*\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0011\u0010\u0014\u001a\u00020\u0013*\u00020\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a3\u0010\u0016\u001a\u0004\u0018\u00010\u0013*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0013\u0010\u0018\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0018\u0010\u0003\u001a\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0019\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u001a\u0010\u0015\u001a\u0019\u0010\u001c\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u001b\u001a\u00020\b¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Landroid/net/Uri;", "", "c", "(Landroid/net/Uri;)Z", "e", "Landroid/content/Context;", "context", "", "", "extraInfoMap", "shouldHandleInternalScheme", "LDr/a;", "inAppBrowserOpenType", "a", "(Landroid/net/Uri;Landroid/content/Context;Ljava/util/Map;ZLDr/a;)Z", "i", "(Landroid/net/Uri;)Landroid/net/Uri;", "g", "(Landroid/net/Uri;Landroid/content/Context;)Ljava/lang/String;", "Landroid/content/Intent;", "m", "(Landroid/net/Uri;)Landroid/content/Intent;", "k", "(Landroid/net/Uri;Landroid/content/Context;Ljava/util/Map;)Landroid/content/Intent;", "f", "sourceUri", "j", "applicationId", "d", "(Landroid/net/Uri;Ljava/lang/String;)Z", "core_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class c {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final boolean a(Uri uri, Context context, Map<String, String> map, boolean z, a aVar) throws NoWhenBranchMatchedException {
        Intent intent;
        Intrinsics.j(uri, "<this>");
        Intrinsics.j(context, "context");
        Intrinsics.j(aVar, "inAppBrowserOpenType");
        boolean zM = Er.a.m(uri, context, map, z);
        if (zM) {
            return true;
        }
        if (zM) {
            throw new NoWhenBranchMatchedException();
        }
        Intent intentK = k(uri, context, map);
        if (intentK == null) {
            if (aVar instanceof a.C0014a) {
                intent = ((a.C0014a) aVar).getIntent();
            } else if (Intrinsics.e(aVar, a.b.a)) {
                intent = (Intent) b.a.a().invoke(context, i(uri));
            } else {
                if (!Intrinsics.e(aVar, a.c.a)) {
                    throw new NoWhenBranchMatchedException();
                }
                intent = null;
            }
            intentK = intent;
        }
        if (intentK != null) {
            try {
                context.startActivity(intentK.addFlags(Op.c.SECRET_CHAT_TYPE));
                return true;
            } catch (ActivityNotFoundException unused) {
            }
        }
        return false;
    }

    public static /* synthetic */ boolean b(Uri uri, Context context, Map map, boolean z, a aVar, int i, Object obj) {
        if ((i & 2) != 0) {
            map = null;
        }
        return a(uri, context, map, z, aVar);
    }

    public static final boolean c(Uri uri) {
        Intrinsics.j(uri, "<this>");
        return s.J(uri.getScheme(), "http", true) || s.J(uri.getScheme(), "https", true);
    }

    public static final boolean d(Uri uri, String str) {
        Intrinsics.j(uri, "<this>");
        Intrinsics.j(str, "applicationId");
        if (s.K(uri.getScheme(), "content", false, 2, (Object) null)) {
            try {
                PackageManager packageManager = Kp.c.b(Kp.b.a).getPackageManager();
                String authority = uri.getAuthority();
                Intrinsics.g(authority);
                ProviderInfo providerInfoResolveContentProvider = packageManager.resolveContentProvider(authority, 0);
                String path = uri.getPath();
                Intrinsics.g(path);
                File file = new File(path);
                if (Intrinsics.e(providerInfoResolveContentProvider != null ? providerInfoResolveContentProvider.packageName : null, str)) {
                    if (!Intrinsics.e(file.getAbsolutePath(), file.getCanonicalPath())) {
                        return true;
                    }
                }
                return false;
            } catch (IOException unused) {
                return true;
            } catch (NullPointerException unused2) {
                return false;
            }
        }
        if (!s.K(uri.getScheme(), "file", false, 2, (Object) null)) {
            return false;
        }
        try {
            String path2 = uri.getPath();
            Intrinsics.g(path2);
            File file2 = new File(path2);
            File fileN = C1064B.n(C1064B.a, null, 1, null);
            String canonicalPath = file2.getCanonicalPath();
            Intrinsics.i(canonicalPath, "getCanonicalPath(...)");
            String canonicalPath2 = fileN.getCanonicalPath();
            Intrinsics.i(canonicalPath2, "getCanonicalPath(...)");
            return s.Y(canonicalPath, canonicalPath2, false, 2, (Object) null);
        } catch (IOException unused3) {
            return true;
        } catch (NullPointerException unused4) {
            return false;
        }
    }

    public static final boolean e(Uri uri) {
        String host;
        Intrinsics.j(uri, "<this>");
        if (!c(uri)) {
            return false;
        }
        String host2 = uri.getHost();
        return (host2 != null && s.J(host2, "kakao.com", true)) || ((host = uri.getHost()) != null && s.H(host, ".kakao.com", true));
    }

    public static final boolean f(Uri uri) {
        String scheme;
        return uri.getScheme() == null || ((scheme = uri.getScheme()) != null && StringsKt__StringsKt.f0(scheme, ".", false, 2, (Object) null));
    }

    public static final String g(Uri uri, Context context) {
        String type;
        Intrinsics.j(uri, "<this>");
        Intrinsics.j(context, "context");
        boolean z = true;
        if (s.J("content", uri.getScheme(), true) && (type = context.getContentResolver().getType(uri)) != null && !StringsKt__StringsKt.z0(type)) {
            return type;
        }
        String strGuessContentTypeFromName = URLConnection.guessContentTypeFromName(uri.toString());
        if (strGuessContentTypeFromName != null && !StringsKt__StringsKt.z0(strGuessContentTypeFromName)) {
            z = false;
        }
        if (z) {
            strGuessContentTypeFromName = null;
        }
        return strGuessContentTypeFromName == null ? MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(uri.toString())) : strGuessContentTypeFromName;
    }

    public static /* synthetic */ String h(Uri uri, Context context, int i, Object obj) {
        if ((i & 1) != 0) {
            context = Kp.c.b(Kp.b.a);
        }
        return g(uri, context);
    }

    public static final Uri i(Uri uri) {
        Intrinsics.j(uri, "<this>");
        try {
            if (!f(uri)) {
                return uri;
            }
            String strGuessUrl = URLUtil.guessUrl(uri.toString());
            Intrinsics.i(strGuessUrl, "guessUrl(...)");
            return Uri.parse(strGuessUrl);
        } catch (Exception unused) {
            return null;
        }
    }

    public static final Intent j(Uri uri) {
        if (!((Boolean) b.a.b().invoke(String.valueOf(i(uri)))).booleanValue()) {
            return null;
        }
        Uri uri2 = Uri.parse(uri.toString());
        Intrinsics.i(uri2, "parse(...)");
        return m(uri2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Intent k(Uri uri, Context context, Map<String, String> map) throws NoWhenBranchMatchedException {
        Intrinsics.j(uri, "<this>");
        Intrinsics.j(context, "context");
        Uri uriI = i(uri);
        if (uriI == null) {
            return null;
        }
        boolean zC = c(uriI);
        if (!zC) {
            if (zC) {
                throw new NoWhenBranchMatchedException();
            }
            return j(uri);
        }
        d dVarA = e.a.a(uriI);
        if (dVarA != null) {
            return dVarA.a(context, uriI, map);
        }
        return null;
    }

    public static /* synthetic */ Intent l(Uri uri, Context context, Map map, int i, Object obj) {
        if ((i & 2) != 0) {
            map = null;
        }
        return k(uri, context, map);
    }

    public static final Intent m(Uri uri) {
        Intrinsics.j(uri, "<this>");
        String scheme = uri.getScheme();
        if (scheme != null) {
            Locale locale = Locale.getDefault();
            Intrinsics.i(locale, "getDefault(...)");
            String lowerCase = scheme.toLowerCase(locale);
            Intrinsics.i(lowerCase, "toLowerCase(...)");
            if (!Intrinsics.e(scheme, lowerCase)) {
                Locale locale2 = Locale.getDefault();
                Intrinsics.i(locale2, "getDefault(...)");
                String lowerCase2 = scheme.toLowerCase(locale2);
                Intrinsics.i(lowerCase2, "toLowerCase(...)");
                String string = uri.toString();
                Intrinsics.i(string, "toString(...)");
                String strSubstring = string.substring(scheme.length());
                Intrinsics.i(strSubstring, "substring(...)");
                uri = Uri.parse(lowerCase2 + strSubstring);
            }
        }
        Intent intent = new Intent("android.intent.action.VIEW", uri);
        intent.addFlags(Op.c.SECRET_CHAT_TYPE);
        return intent;
    }
}
