package Hp;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ry0.InterfaceC0661a;
import sP.s;

/* JADX INFO: compiled from: ConnectionOpenLink.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\rH&¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"LHp/b;", "LFp/a;", "Landroid/content/Intent;", "intent", "<init>", "(Landroid/content/Intent;)V", "Landroid/content/Context;", "context", "LsP/s;", "chain", "", "a", "(Landroid/content/Context;LsP/s;)V", "Landroid/net/Uri;", "uri", "d", "(Landroid/content/Context;Landroid/net/Uri;)Landroid/content/Intent;", "Landroid/content/Intent;", "c", "()Landroid/content/Intent;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class b implements InterfaceC0661a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Intent intent;

    public b(Intent intent) {
        Intrinsics.j(intent, "intent");
        this.intent = intent;
    }

    @Override // ry0.InterfaceC0661a
    public void a(Context context, s chain) {
        Intrinsics.j(context, "context");
        Intrinsics.j(chain, "chain");
        chain.q(2);
        Intent intentD = d(context, this.intent.getData());
        if (intentD != null) {
            context.startActivity(intentD);
        }
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Intent getIntent() {
        return this.intent;
    }

    public abstract Intent d(Context context, Uri uri);
}
