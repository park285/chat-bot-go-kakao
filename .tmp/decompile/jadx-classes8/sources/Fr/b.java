package Fr;

import android.content.Context;
import android.net.Uri;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TalkSchemeHandler.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b'\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J=\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J5\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH&¢\u0006\u0004\b\u0011\u0010\u0012J5\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH&¢\u0006\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0018"}, d2 = {"LFr/b;", "", "LEr/b;", "talkSchemeType", "<init>", "(LEr/b;)V", "Landroid/content/Context;", "context", "Landroid/net/Uri;", "uri", "", "", "extraInfoMap", "", "shouldHandleInternalScheme", "d", "(Landroid/content/Context;Landroid/net/Uri;Ljava/util/Map;Z)Z", "c", "(Landroid/content/Context;Landroid/net/Uri;Ljava/util/Map;)Z", "b", "a", "LEr/b;", "()Ljava/lang/String;", "host", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Er.b talkSchemeType;

    public b(Er.b bVar) {
        Intrinsics.j(bVar, "talkSchemeType");
        this.talkSchemeType = bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean e(b bVar, Context context, Uri uri, Map map, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handleScheme");
        }
        if ((i & 4) != 0) {
            map = null;
        }
        return bVar.d(context, uri, map, z);
    }

    public abstract String a();

    public abstract boolean b(Context context, Uri uri, Map<String, String> extraInfoMap);

    public abstract boolean c(Context context, Uri uri, Map<String, String> extraInfoMap);

    public final boolean d(Context context, Uri uri, Map<String, String> extraInfoMap, boolean shouldHandleInternalScheme) {
        Intrinsics.j(context, "context");
        Intrinsics.j(uri, "uri");
        if (shouldHandleInternalScheme && c(context, uri, extraInfoMap)) {
            return true;
        }
        return b(context, uri, extraInfoMap);
    }
}
