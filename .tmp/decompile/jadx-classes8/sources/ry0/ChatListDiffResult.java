package ry0;

import cs.ChatRoomEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ry0.C2603J0;

/* JADX INFO: renamed from: hp.f, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: ChatMapDiffResult.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\u0018R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0018R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u0019\u0010\u0018R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u001c\u0010\u001e¨\u0006\u001f"}, d2 = {"Lhp/f;", "", "", "Lcs/g;", "addList", "removeList", "updateList", "allList", "Lhp/J0$b;", "status", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lhp/J0$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "b", "c", "e", "d", "Lhp/J0$b;", "()Lhp/J0$b;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ChatListDiffResult {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final List<ChatRoomEntity> addList;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final List<ChatRoomEntity> removeList;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final List<ChatRoomEntity> updateList;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final List<ChatRoomEntity> allList;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final C2603J0.b status;

    public ChatListDiffResult() {
        this(null, null, null, null, null, 31, null);
    }

    public final List<ChatRoomEntity> a() {
        return this.addList;
    }

    public final List<ChatRoomEntity> b() {
        return this.allList;
    }

    public final List<ChatRoomEntity> c() {
        return this.removeList;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final C2603J0.b getStatus() {
        return this.status;
    }

    public final List<ChatRoomEntity> e() {
        return this.updateList;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatListDiffResult)) {
            return false;
        }
        ChatListDiffResult chatListDiffResult = (ChatListDiffResult) other;
        return Intrinsics.e(this.addList, chatListDiffResult.addList) && Intrinsics.e(this.removeList, chatListDiffResult.removeList) && Intrinsics.e(this.updateList, chatListDiffResult.updateList) && Intrinsics.e(this.allList, chatListDiffResult.allList) && this.status == chatListDiffResult.status;
    }

    public int hashCode() {
        return (((((((this.addList.hashCode() * 31) + this.removeList.hashCode()) * 31) + this.updateList.hashCode()) * 31) + this.allList.hashCode()) * 31) + this.status.hashCode();
    }

    public String toString() {
        return "ChatListDiffResult(addList=" + this.addList + ", removeList=" + this.removeList + ", updateList=" + this.updateList + ", allList=" + this.allList + ", status=" + this.status + ")";
    }

    public ChatListDiffResult(List<ChatRoomEntity> list, List<ChatRoomEntity> list2, List<ChatRoomEntity> list3, List<ChatRoomEntity> list4, C2603J0.b bVar) {
        Intrinsics.j(list, "addList");
        Intrinsics.j(list2, "removeList");
        Intrinsics.j(list3, "updateList");
        Intrinsics.j(list4, "allList");
        Intrinsics.j(bVar, "status");
        this.addList = list;
        this.removeList = list2;
        this.updateList = list3;
        this.allList = list4;
        this.status = bVar;
    }

    public /* synthetic */ ChatListDiffResult(List list, List list2, List list3, List list4, C2603J0.b bVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? CollectionsKt.emptyList() : list2, (i & 4) != 0 ? CollectionsKt.emptyList() : list3, (i & 8) != 0 ? CollectionsKt.emptyList() : list4, (i & 16) != 0 ? C2603J0.b.NOT_FETCHED : bVar);
    }
}
