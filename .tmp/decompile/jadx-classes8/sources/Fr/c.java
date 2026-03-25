package Fr;

import android.content.Context;
import android.net.Uri;
import androidx.fragment.app.l;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: WebSchemeFragmentHandler.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ7\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH&¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0011\u001a\u0004\u0018\u00010\fH&¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"LFr/c;", "", "<init>", "()V", "Landroid/net/Uri;", "uri", "", "c", "(Landroid/net/Uri;)Z", "Landroid/content/Context;", "context", "", "", "extraInfoMap", "Landroidx/fragment/app/l;", "a", "(Landroid/content/Context;Landroid/net/Uri;Ljava/util/Map;)Landroidx/fragment/app/l;", "b", "()Ljava/lang/String;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class c {
    public abstract l a(Context context, Uri uri, Map<String, String> extraInfoMap);

    public abstract String b();

    public abstract boolean c(Uri uri);
}
