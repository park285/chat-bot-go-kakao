package ry0;

import eq.AbstractC1996l2;
import jq.c;
import jq.m;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Xp.C, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LocoResult.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Leq/l2$a;", "LXp/E;", "b", "(Leq/l2$a;)LXp/E;", "Ljq/c;", "LXp/e;", "a", "(Ljq/c;)LXp/e;", "loco_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class C1283C {

    /* JADX INFO: renamed from: Xp.C$a */
    /* JADX INFO: compiled from: LocoResult.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[c.values().length];
            try {
                iArr[c.INVALID_PAYLOAD_SIZE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final LocoArgumentError a(c cVar) throws NoWhenBranchMatchedException {
        Intrinsics.j(cVar, "<this>");
        if (a.a[cVar.ordinal()] == 1) {
            return new LocoArgumentError(EnumC1300f.OverSizePayload);
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final LocoStatusError b(AbstractC1996l2.Error error) {
        Intrinsics.j(error, "<this>");
        m mVarA = m.INSTANCE.a(error.getStatus());
        if (mVarA == null) {
            mVarA = m.Undefined;
        }
        return new LocoStatusError(mVarA, error.getMessage(), error.getUrl(), error.getUrlLabel());
    }
}
