package wq;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MediaStoreItemActions.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\n"}, d2 = {"Lwq/f;", "", "d", "c", "b", "a", "Lwq/f$a;", "Lwq/f$b;", "Lwq/f$c;", "Lwq/f$d;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface f {

    /* JADX INFO: compiled from: MediaStoreItemActions.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lwq/f$a;", "Lwq/f;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class a implements f {
        public static final a a = new a();

        public boolean equals(Object other) {
            return this == other || (other instanceof a);
        }

        public int hashCode() {
            return 1678824468;
        }

        public String toString() {
            return "ClearSelect";
        }
    }

    /* JADX INFO: compiled from: MediaStoreItemActions.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"Lwq/f$b;", "Lwq/f;", "", "id", "<init>", "(J)V", "a", "J", "()J", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements f {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final long id;

        public b(long j) {
            this.id = j;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getId() {
            return this.id;
        }
    }

    /* JADX INFO: compiled from: MediaStoreItemActions.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u000b\u001a\u0004\b\n\u0010\rR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010¨\u0006\u0011"}, d2 = {"Lwq/f$c;", "Lwq/f;", "", "startIndex", "endIndex", "", "LBq/d;", "updatedSelectedItems", "<init>", "(IILjava/util/List;)V", "a", "I", "b", "()I", "c", "Ljava/util/List;", "()Ljava/util/List;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements f {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final int startIndex;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final int endIndex;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final List<Bq.d> updatedSelectedItems;

        /* JADX WARN: Multi-variable type inference failed */
        public c(int i, int i2, List<? extends Bq.d> list) {
            Intrinsics.j(list, "updatedSelectedItems");
            this.startIndex = i;
            this.endIndex = i2;
            this.updatedSelectedItems = list;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getEndIndex() {
            return this.endIndex;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getStartIndex() {
            return this.startIndex;
        }

        public final List<Bq.d> c() {
            return this.updatedSelectedItems;
        }
    }

    /* JADX INFO: compiled from: MediaStoreItemActions.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"Lwq/f$d;", "Lwq/f;", "", "id", "<init>", "(J)V", "a", "J", "()J", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d implements f {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final long id;

        public d(long j) {
            this.id = j;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getId() {
            return this.id;
        }
    }
}
