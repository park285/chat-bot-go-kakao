package ry0;

import android.content.Intent;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Fp.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ConnectionOsComposite.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\b\b'\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"LFp/t;", "LFp/k;", "", "Landroid/content/Intent;", "intent", "", "connections", "<init>", "(Landroid/content/Intent;Ljava/util/List;)V", "e", "Ljava/util/List;", "p", "()Ljava/util/List;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class AbstractC0689t extends AbstractC0671k {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final List<AbstractC0671k> connections;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC0689t(Intent intent, List<? extends AbstractC0671k> list) {
        super(intent);
        Intrinsics.j(intent, "intent");
        Intrinsics.j(list, "connections");
        this.connections = list;
    }

    public List<AbstractC0671k> p() {
        return this.connections;
    }
}
