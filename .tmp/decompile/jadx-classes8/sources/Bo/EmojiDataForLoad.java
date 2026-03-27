package Bo;

import com.kakao.talk.chat.emoji.EmojiInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Bo.c, reason: from toString */
/* JADX INFO: compiled from: EmojiDataForLoad.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001b\u0010 \u001a\u0004\b\u0019\u0010!R\u0017\u0010\u000b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\"\u0010\u001e\u001a\u0004\b\"\u0010\u001f¨\u0006#"}, d2 = {"LBo/c;", "", "", "Lcom/kakao/talk/chat/emoji/EmojiInfo;", "emojiInfo", "", "size", "", "fitEmojiToLineForce", "LBo/d;", "emojiResourceSizeType", "isVerticalAlignCenterWithText", "<init>", "(Ljava/util/List;Ljava/lang/Integer;ZLBo/d;Z)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "b", "Ljava/lang/Integer;", "d", "()Ljava/lang/Integer;", "c", "Z", "()Z", "LBo/d;", "()LBo/d;", "e", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class EmojiDataForLoad {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final List<EmojiInfo> emojiInfo;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final Integer size;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean fitEmojiToLineForce;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final d emojiResourceSizeType;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean isVerticalAlignCenterWithText;

    public EmojiDataForLoad() {
        this(null, null, false, null, false, 31, null);
    }

    public final List<EmojiInfo> a() {
        return this.emojiInfo;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final d getEmojiResourceSizeType() {
        return this.emojiResourceSizeType;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getFitEmojiToLineForce() {
        return this.fitEmojiToLineForce;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Integer getSize() {
        return this.size;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getIsVerticalAlignCenterWithText() {
        return this.isVerticalAlignCenterWithText;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EmojiDataForLoad)) {
            return false;
        }
        EmojiDataForLoad emojiDataForLoad = (EmojiDataForLoad) other;
        return Intrinsics.e(this.emojiInfo, emojiDataForLoad.emojiInfo) && Intrinsics.e(this.size, emojiDataForLoad.size) && this.fitEmojiToLineForce == emojiDataForLoad.fitEmojiToLineForce && this.emojiResourceSizeType == emojiDataForLoad.emojiResourceSizeType && this.isVerticalAlignCenterWithText == emojiDataForLoad.isVerticalAlignCenterWithText;
    }

    public int hashCode() {
        int iHashCode = this.emojiInfo.hashCode() * 31;
        Integer num = this.size;
        return ((((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + Boolean.hashCode(this.fitEmojiToLineForce)) * 31) + this.emojiResourceSizeType.hashCode()) * 31) + Boolean.hashCode(this.isVerticalAlignCenterWithText);
    }

    public String toString() {
        return "EmojiDataForLoad(emojiInfo=" + this.emojiInfo + ", size=" + this.size + ", fitEmojiToLineForce=" + this.fitEmojiToLineForce + ", emojiResourceSizeType=" + this.emojiResourceSizeType + ", isVerticalAlignCenterWithText=" + this.isVerticalAlignCenterWithText + ")";
    }

    public EmojiDataForLoad(List<EmojiInfo> list, Integer num, boolean z, d dVar, boolean z2) {
        Intrinsics.j(list, "emojiInfo");
        Intrinsics.j(dVar, "emojiResourceSizeType");
        this.emojiInfo = list;
        this.size = num;
        this.fitEmojiToLineForce = z;
        this.emojiResourceSizeType = dVar;
        this.isVerticalAlignCenterWithText = z2;
    }

    public /* synthetic */ EmojiDataForLoad(List list, Integer num, boolean z, d dVar, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CollectionsKt.emptyList() : list, (i & 2) != 0 ? null : num, (i & 4) != 0 ? false : z, (i & 8) != 0 ? d.TINY : dVar, (i & 16) != 0 ? true : z2);
    }
}
