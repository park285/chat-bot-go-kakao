package ry0;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: hp.o, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: ChatMapDiffResult.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010%\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019¨\u0006\u001a"}, d2 = {"Lhp/o;", "", "", "", "Lhp/t;", "chatMap", "Lhp/o0;", "diffType", "<init>", "(Ljava/util/Map;Lhp/o0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Map;", "()Ljava/util/Map;", "b", "Lhp/o0;", "()Lhp/o0;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ChatMapDiffResult {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final Map<Long, C2730t> chatMap;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final EnumC2714o0 diffType;

    public ChatMapDiffResult(Map<Long, C2730t> map, EnumC2714o0 enumC2714o0) {
        Intrinsics.j(map, "chatMap");
        Intrinsics.j(enumC2714o0, "diffType");
        this.chatMap = map;
        this.diffType = enumC2714o0;
    }

    public final Map<Long, C2730t> a() {
        return this.chatMap;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final EnumC2714o0 getDiffType() {
        return this.diffType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatMapDiffResult)) {
            return false;
        }
        ChatMapDiffResult chatMapDiffResult = (ChatMapDiffResult) other;
        return Intrinsics.e(this.chatMap, chatMapDiffResult.chatMap) && this.diffType == chatMapDiffResult.diffType;
    }

    public int hashCode() {
        return (this.chatMap.hashCode() * 31) + this.diffType.hashCode();
    }

    public String toString() {
        return "ChatMapDiffResult(chatMap=" + this.chatMap + ", diffType=" + this.diffType + ")";
    }
}
