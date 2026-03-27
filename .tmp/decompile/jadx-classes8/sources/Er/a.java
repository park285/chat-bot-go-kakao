package Er;

import Er.b;
import Gr.c;
import android.content.Context;
import android.net.Uri;
import java.util.Locale;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TalkSchemeExt.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\u001a7\u0010\b\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t\u001a=\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u00002\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a=\u0010\r\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u00002\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\f\u001a'\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a'\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u000f\u001a'\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u000f\u001a'\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u000f\u001a'\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u000f\u001a'\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u000f\u001a'\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u000f\u001a'\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u000f\u001a'\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0017\u0010\u000f\u001a\u001f\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Landroid/net/Uri;", "Landroid/content/Context;", "context", "", "", "extraInfoMap", "", "shouldHandleInternalScheme", "m", "(Landroid/net/Uri;Landroid/content/Context;Ljava/util/Map;Z)Z", "uri", "k", "(Landroid/content/Context;Landroid/net/Uri;Ljava/util/Map;Z)Z", "h", "f", "(Landroid/content/Context;Landroid/net/Uri;Z)Z", "c", "j", "g", "d", "i", "e", "b", "l", "a", "(Landroid/content/Context;Landroid/net/Uri;)Z", "core_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class a {
    public static final boolean a(Context context, Uri uri) {
        return c.a.a().a(uri).b(context, uri);
    }

    public static final boolean b(Context context, Uri uri, boolean z) {
        return Fr.b.e(c.a.b().a(uri), context, uri, null, z, 4, null);
    }

    public static final boolean c(Context context, Uri uri, boolean z) {
        return Fr.b.e(c.a.c().a(uri), context, uri, null, z, 4, null);
    }

    public static final boolean d(Context context, Uri uri, boolean z) {
        return Fr.b.e(c.a.d().a(uri), context, uri, null, z, 4, null);
    }

    public static final boolean e(Context context, Uri uri, boolean z) {
        return Fr.b.e(c.a.e().a(uri), context, uri, null, z, 4, null);
    }

    public static final boolean f(Context context, Uri uri, boolean z) {
        return Fr.b.e(c.a.f().a(uri), context, uri, null, z, 4, null);
    }

    public static final boolean g(Context context, Uri uri, boolean z) {
        return Fr.b.e(c.a.g().a(uri), context, uri, null, z, 4, null);
    }

    public static final boolean h(Context context, Uri uri, Map<String, String> map, boolean z) {
        return c.a.h().a(uri).d(context, uri, map, z);
    }

    public static final boolean i(Context context, Uri uri, boolean z) {
        return Fr.b.e(c.a.i().a(uri), context, uri, null, z, 4, null);
    }

    public static final boolean j(Context context, Uri uri, boolean z) {
        return Fr.b.e(c.a.j().a(uri), context, uri, null, z, 4, null);
    }

    public static final boolean k(Context context, Uri uri, Map<String, String> map, boolean z) {
        return c.a.k().a(uri).d(context, uri, map, z);
    }

    @Deprecated
    public static final boolean l(Context context, Uri uri, boolean z) {
        return Fr.b.e(c.a.l().a(uri), context, uri, null, z, 4, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final boolean m(Uri uri, Context context, Map<String, String> map, boolean z) throws NoWhenBranchMatchedException {
        String lowerCase;
        Intrinsics.j(uri, "<this>");
        Intrinsics.j(context, "context");
        b.Companion companion = b.INSTANCE;
        String scheme = uri.getScheme();
        if (scheme != null) {
            lowerCase = scheme.toLowerCase(Locale.ROOT);
            Intrinsics.i(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        b bVarA = companion.a(lowerCase);
        if (Intrinsics.e(bVarA, b.k.b)) {
            return k(context, uri, map, z);
        }
        if (Intrinsics.e(bVarA, b.h.b)) {
            return h(context, uri, map, z);
        }
        if (Intrinsics.e(bVarA, b.f.b)) {
            return f(context, uri, z);
        }
        if (Intrinsics.e(bVarA, b.c.b)) {
            return c(context, uri, z);
        }
        if (Intrinsics.e(bVarA, b.j.b)) {
            return j(context, uri, z);
        }
        if (Intrinsics.e(bVarA, b.g.b)) {
            return g(context, uri, z);
        }
        if (Intrinsics.e(bVarA, b.d.b)) {
            return d(context, uri, z);
        }
        if (Intrinsics.e(bVarA, b.i.b)) {
            return i(context, uri, z);
        }
        if (Intrinsics.e(bVarA, b.e.b)) {
            return e(context, uri, z);
        }
        if (Intrinsics.e(bVarA, b.C0020b.b)) {
            return b(context, uri, z);
        }
        if (Intrinsics.e(bVarA, b.l.b)) {
            return l(context, uri, z);
        }
        if (Intrinsics.e(bVarA, b.m.b)) {
            return a(context, uri);
        }
        throw new NoWhenBranchMatchedException();
    }
}
