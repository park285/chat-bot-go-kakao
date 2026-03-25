package cs;

import iq.EnumC2825b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ExpiringMediaAlarmLogEntity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001BK\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u000f\u0010\u0016R\u001a\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0013\u0010\u0016R\u001a\u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u001a\u0010\t\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0010\u001a\u0004\b\u0019\u0010\u0012R\u001a\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcs/l;", "", "", "id", "", "controlPolicy_n", "controlPolicy_d", "controlPolicy_e", "controlPolicy_h", "controlPolicy_m", "createdAt", "", "isRead", "<init>", "(JIIIIIJZ)V", "a", "J", "g", "()J", "b", "I", "e", "()I", "c", "d", "f", "h", "Z", "()Z", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class l {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final long id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int controlPolicy_n;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final int controlPolicy_d;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final int controlPolicy_e;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final int controlPolicy_h;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final int controlPolicy_m;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final long createdAt;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final boolean isRead;

    public l(long j, int i, int i2, int i3, int i4, int i5, long j2, boolean z) {
        this.id = j;
        this.controlPolicy_n = i;
        this.controlPolicy_d = i2;
        this.controlPolicy_e = i3;
        this.controlPolicy_h = i4;
        this.controlPolicy_m = i5;
        this.createdAt = j2;
        this.isRead = z;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getControlPolicy_d() {
        return this.controlPolicy_d;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getControlPolicy_e() {
        return this.controlPolicy_e;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getControlPolicy_h() {
        return this.controlPolicy_h;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getControlPolicy_m() {
        return this.controlPolicy_m;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getControlPolicy_n() {
        return this.controlPolicy_n;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final long getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getIsRead() {
        return this.isRead;
    }

    public /* synthetic */ l(long j, int i, int i2, int i3, int i4, int i5, long j2, boolean z, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? 0L : j, i, i2, i3, i4, i5, j2, (i6 & EnumC2825b.GCM_TAG_BITS_LENGTH) != 0 ? false : z);
    }
}
