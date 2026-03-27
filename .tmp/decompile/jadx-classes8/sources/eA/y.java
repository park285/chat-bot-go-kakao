package eA;

import android.net.Uri;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MusicEvent.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u0010B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bB#\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\"\u0010\u001b\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"LeA/y;", "LUp/a;", "", "type", "<init>", "(I)V", "", "any", "(ILjava/lang/Object;)V", "Landroid/net/Uri;", "uri", "(ILandroid/net/Uri;)V", "(ILjava/lang/Object;Landroid/net/Uri;)V", "", "toString", "()Ljava/lang/String;", "a", "I", "()I", "b", "Ljava/lang/Object;", "()Ljava/lang/Object;", "c", "Landroid/net/Uri;", "()Landroid/net/Uri;", "setScheme", "(Landroid/net/Uri;)V", "scheme", "d", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class y extends Up.a {
    public static final int e = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int type;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Object any;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public Uri scheme;

    public y(int i) {
        Uri uri = Uri.EMPTY;
        Intrinsics.i(uri, "EMPTY");
        this.scheme = uri;
        this.type = i;
        this.any = null;
    }

    @Override // Up.a
    /* JADX INFO: renamed from: a, reason: from getter */
    public int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public Object getAny() {
        return this.any;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Uri getScheme() {
        return this.scheme;
    }

    public String toString() {
        return y.class.getSimpleName() + "." + getType() + " " + getAny() + ", scheme=" + this.scheme;
    }

    public y(int i, Object obj) {
        Uri uri = Uri.EMPTY;
        Intrinsics.i(uri, "EMPTY");
        this.scheme = uri;
        this.type = i;
        this.any = obj;
    }

    public y(int i, Uri uri) {
        Intrinsics.j(uri, "uri");
        Intrinsics.i(Uri.EMPTY, "EMPTY");
        this.type = i;
        this.any = null;
        this.scheme = uri;
    }

    public y(int i, Object obj, Uri uri) {
        Intrinsics.j(uri, "uri");
        Intrinsics.i(Uri.EMPTY, "EMPTY");
        this.type = i;
        this.any = obj;
        this.scheme = uri;
    }
}
