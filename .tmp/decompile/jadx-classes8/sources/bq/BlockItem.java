package bq;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: bq.a, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: BlockItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001B\u007f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0018\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0006¢\u0006\f\n\u0004\b$\u0010\"\u001a\u0004\b\u001d\u0010#R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b%\u0010\"\u001a\u0004\b$\u0010#R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u001b\u001a\u0004\b%\u0010\u001cR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b'\u0010\u001e\u001a\u0004\b(\u0010 R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b)\u0010\"\u001a\u0004\b'\u0010#R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0006¢\u0006\f\n\u0004\b(\u0010\"\u001a\u0004\b&\u0010#R\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010\"\u001a\u0004\b)\u0010#¨\u0006*"}, d2 = {"Lbq/a;", "", "", "blockRevision", "", "isFull", "", "", "blockedUserIds", "blockedTypes", "deletedUserIds", "plusBlockRevision", "plusIsFull", "plusBlockedUserIds", "plusBlockedTypes", "plusDeletedUserIds", "<init>", "(Ljava/lang/Integer;ZLjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;ZLjava/util/List;Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "b", "Z", "j", "()Z", "c", "Ljava/util/List;", "()Ljava/util/List;", "d", "e", "f", "g", "i", "h", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BlockItem {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final Integer blockRevision;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean isFull;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final List<Long> blockedUserIds;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final List<Integer> blockedTypes;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final List<Long> deletedUserIds;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final Integer plusBlockRevision;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final boolean plusIsFull;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public final List<Long> plusBlockedUserIds;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final List<Integer> plusBlockedTypes;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public final List<Long> plusDeletedUserIds;

    public BlockItem(Integer num, boolean z, List<Long> list, List<Integer> list2, List<Long> list3, Integer num2, boolean z2, List<Long> list4, List<Integer> list5, List<Long> list6) {
        Intrinsics.j(list, "blockedUserIds");
        Intrinsics.j(list2, "blockedTypes");
        Intrinsics.j(list3, "deletedUserIds");
        Intrinsics.j(list4, "plusBlockedUserIds");
        Intrinsics.j(list5, "plusBlockedTypes");
        Intrinsics.j(list6, "plusDeletedUserIds");
        this.blockRevision = num;
        this.isFull = z;
        this.blockedUserIds = list;
        this.blockedTypes = list2;
        this.deletedUserIds = list3;
        this.plusBlockRevision = num2;
        this.plusIsFull = z2;
        this.plusBlockedUserIds = list4;
        this.plusBlockedTypes = list5;
        this.plusDeletedUserIds = list6;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Integer getBlockRevision() {
        return this.blockRevision;
    }

    public final List<Integer> b() {
        return this.blockedTypes;
    }

    public final List<Long> c() {
        return this.blockedUserIds;
    }

    public final List<Long> d() {
        return this.deletedUserIds;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Integer getPlusBlockRevision() {
        return this.plusBlockRevision;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BlockItem)) {
            return false;
        }
        BlockItem blockItem = (BlockItem) other;
        return Intrinsics.e(this.blockRevision, blockItem.blockRevision) && this.isFull == blockItem.isFull && Intrinsics.e(this.blockedUserIds, blockItem.blockedUserIds) && Intrinsics.e(this.blockedTypes, blockItem.blockedTypes) && Intrinsics.e(this.deletedUserIds, blockItem.deletedUserIds) && Intrinsics.e(this.plusBlockRevision, blockItem.plusBlockRevision) && this.plusIsFull == blockItem.plusIsFull && Intrinsics.e(this.plusBlockedUserIds, blockItem.plusBlockedUserIds) && Intrinsics.e(this.plusBlockedTypes, blockItem.plusBlockedTypes) && Intrinsics.e(this.plusDeletedUserIds, blockItem.plusDeletedUserIds);
    }

    public final List<Integer> f() {
        return this.plusBlockedTypes;
    }

    public final List<Long> g() {
        return this.plusBlockedUserIds;
    }

    public final List<Long> h() {
        return this.plusDeletedUserIds;
    }

    public int hashCode() {
        Integer num = this.blockRevision;
        int iHashCode = (((((((((num == null ? 0 : num.hashCode()) * 31) + Boolean.hashCode(this.isFull)) * 31) + this.blockedUserIds.hashCode()) * 31) + this.blockedTypes.hashCode()) * 31) + this.deletedUserIds.hashCode()) * 31;
        Integer num2 = this.plusBlockRevision;
        return ((((((((iHashCode + (num2 != null ? num2.hashCode() : 0)) * 31) + Boolean.hashCode(this.plusIsFull)) * 31) + this.plusBlockedUserIds.hashCode()) * 31) + this.plusBlockedTypes.hashCode()) * 31) + this.plusDeletedUserIds.hashCode();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getPlusIsFull() {
        return this.plusIsFull;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final boolean getIsFull() {
        return this.isFull;
    }

    public String toString() {
        return "BlockItem(blockRevision=" + this.blockRevision + ", isFull=" + this.isFull + ", blockedUserIds=" + this.blockedUserIds + ", blockedTypes=" + this.blockedTypes + ", deletedUserIds=" + this.deletedUserIds + ", plusBlockRevision=" + this.plusBlockRevision + ", plusIsFull=" + this.plusIsFull + ", plusBlockedUserIds=" + this.plusBlockedUserIds + ", plusBlockedTypes=" + this.plusBlockedTypes + ", plusDeletedUserIds=" + this.plusDeletedUserIds + ")";
    }
}
