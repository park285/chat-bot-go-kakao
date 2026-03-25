package cs;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ItemEntity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\u000eB5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u000e\u0010\u0014R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0012\u0010\u0017R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u000f\u001a\u0004\b\u0018\u0010\u0011¨\u0006\u0019"}, d2 = {"Lcs/u;", "", "", "itemCode", "", "categoryValue", "order", "enc", "v", "<init>", "(Ljava/lang/String;ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "LHM/r;", "f", "()LHM/r;", "a", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "b", "I", "()I", "Ljava/lang/Integer;", "d", "()Ljava/lang/Integer;", "e", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class u {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String itemCode;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int categoryValue;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Integer order;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Integer enc;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final String v;

    public u(String str, int i, Integer num, Integer num2, String str2) {
        Intrinsics.j(str, "itemCode");
        this.itemCode = str;
        this.categoryValue = i;
        this.order = num;
        this.enc = num2;
        this.v = str2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getCategoryValue() {
        return this.categoryValue;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Integer getEnc() {
        return this.enc;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getItemCode() {
        return this.itemCode;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Integer getOrder() {
        return this.order;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getV() {
        return this.v;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x016c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final HM.r f() {
        /*
            Method dump skipped, instruction units count: 371
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cs.u.f():HM.r");
    }
}
