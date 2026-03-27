package jq;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocoRes.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Ljq/l;", "Ljq/f;", "Ljq/b;", "header", "Ljq/a;", "body", "<init>", "(Ljq/b;Ljq/a;)V", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class l extends f {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(LocoHeader locoHeader, LocoBody locoBody) {
        super(locoHeader, locoBody);
        Intrinsics.j(locoHeader, "header");
        Intrinsics.j(locoBody, "body");
    }
}
