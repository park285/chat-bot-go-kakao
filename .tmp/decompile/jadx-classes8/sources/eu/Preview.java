package eu;

import Yt.ExpiringMediaVideoItem;
import android.net.Uri;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: eu.a, reason: from toString */
/* JADX INFO: compiled from: ExpiringMediaAlarmItemUiState.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012R\u0011\u0010\u0016\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0019\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u001b\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0018R\u0011\u0010\u001d\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0018¨\u0006\u001e"}, d2 = {"Leu/a;", "", "LYt/i;", "data", "<init>", "(LYt/i;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LYt/i;", "()LYt/i;", "Landroid/net/Uri;", "c", "()Landroid/net/Uri;", "thumbnailUri", "e", "()Z", "isVideo", "d", "isExpired", "b", "hasThumbnailFile", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class Preview {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final Yt.i data;

    public Preview(Yt.i iVar) {
        Intrinsics.j(iVar, "data");
        this.data = iVar;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Yt.i getData() {
        return this.data;
    }

    public final boolean b() {
        return this.data.b();
    }

    public final Uri c() {
        return this.data.g();
    }

    public final boolean d() {
        return this.data.e() || this.data.d();
    }

    public final boolean e() {
        return this.data instanceof ExpiringMediaVideoItem;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof Preview) && Intrinsics.e(this.data, ((Preview) other).data);
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    public String toString() {
        return "Preview(data=" + this.data + ")";
    }
}
