package com.kakao.talk.bubble.multiphoto;

import My0.o;
import My0.p;
import Py0.d;
import Qy0.T0;
import Qy0.X;
import Qy0.Y0;
import Qy0.f;
import Qy0.i0;
import iq.EnumC2825b;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: MultiPhotoAttachment.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b*\b\u0087\b\u0018\u0000 M2\u00020\u0001:\u0002'MBÍ\u0001\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0011\u0010\u0012BË\u0001\b\u0010\u0012\u0006\u0010\u0013\u001a\u00020\t\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0002\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0002\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0002\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0002\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0002\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0011\u0010\u0016J'\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b%\u0010&R0\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b'\u0010(\u0012\u0004\b-\u0010.\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R0\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b/\u0010(\u0012\u0004\b2\u0010.\u001a\u0004\b0\u0010*\"\u0004\b1\u0010,R0\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b3\u0010(\u0012\u0004\b5\u0010.\u001a\u0004\b/\u0010*\"\u0004\b4\u0010,R0\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b6\u0010(\u0012\u0004\b9\u0010.\u001a\u0004\b7\u0010*\"\u0004\b8\u0010,R0\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b7\u0010(\u0012\u0004\b<\u0010.\u001a\u0004\b:\u0010*\"\u0004\b;\u0010,R0\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b0\u0010(\u0012\u0004\b?\u0010.\u001a\u0004\b=\u0010*\"\u0004\b>\u0010,R0\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b@\u0010(\u0012\u0004\bC\u0010.\u001a\u0004\bA\u0010*\"\u0004\bB\u0010,R0\u0010\f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bA\u0010(\u0012\u0004\bF\u0010.\u001a\u0004\bD\u0010*\"\u0004\bE\u0010,R0\u0010\r\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b:\u0010(\u0012\u0004\bH\u0010.\u001a\u0004\b6\u0010*\"\u0004\bG\u0010,R0\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b=\u0010(\u0012\u0004\bJ\u0010.\u001a\u0004\b@\u0010*\"\u0004\bI\u0010,R0\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b)\u0010(\u0012\u0004\bL\u0010.\u001a\u0004\b3\u0010*\"\u0004\bK\u0010,¨\u0006N"}, d2 = {"Lcom/kakao/talk/bubble/multiphoto/MultiPhotoAttachment;", "", "", "", "tokenList", "mimeTypeList", "checkSumList", "imageUrls", "thumbnailList", "", "thumbnailWidthList", "thumbnailHeightList", "widthList", "heightList", "", "sizeList", "commentList", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "m", "(Lcom/kakao/talk/bubble/multiphoto/MultiPhotoAttachment;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "k", "()Ljava/util/List;", "setTokenList", "(Ljava/util/List;)V", "getTokenList$annotations", "()V", "b", "f", "setMimeTypeList", "getMimeTypeList$annotations", "c", "setCheckSumList", "getCheckSumList$annotations", "d", "e", "setImageUrls", "getImageUrls$annotations", "i", "setThumbnailList", "getThumbnailList$annotations", "j", "setThumbnailWidthList", "getThumbnailWidthList$annotations", "g", "h", "setThumbnailHeightList", "getThumbnailHeightList$annotations", "l", "setWidthList", "getWidthList$annotations", "setHeightList", "getHeightList$annotations", "setSizeList", "getSizeList$annotations", "setCommentList", "getCommentList$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MultiPhotoAttachment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int l = 8;

    @JvmField
    public static final KSerializer<Object>[] m;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public List<String> tokenList;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public List<String> mimeTypeList;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public List<String> checkSumList;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public List<String> imageUrls;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public List<String> thumbnailList;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public List<Integer> thumbnailWidthList;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public List<Integer> thumbnailHeightList;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public List<Integer> widthList;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public List<Integer> heightList;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public List<Long> sizeList;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public List<String> commentList;

    /* JADX INFO: compiled from: MultiPhotoAttachment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/multiphoto/MultiPhotoAttachment$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/multiphoto/MultiPhotoAttachment;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<MultiPhotoAttachment> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        Y0 y0 = Y0.a;
        KSerializer<Object> fVar = new f<>(y0);
        KSerializer<Object> fVar2 = new f<>(y0);
        KSerializer<Object> fVar3 = new f<>(y0);
        KSerializer<Object> fVar4 = new f<>(y0);
        KSerializer<Object> fVar5 = new f<>(y0);
        X x = X.a;
        m = new KSerializer[]{fVar, fVar2, fVar3, fVar4, fVar5, new f<>(x), new f<>(x), new f<>(x), new f<>(x), new f<>(i0.a), new f<>(y0)};
    }

    public MultiPhotoAttachment() {
        this((List) null, (List) null, (List) null, (List) null, (List) null, (List) null, (List) null, (List) null, (List) null, (List) null, (List) null, 2047, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void m(MultiPhotoAttachment self, d output, SerialDescriptor serialDesc) {
        p[] pVarArr = m;
        if (output.o(serialDesc, 0) || self.tokenList != null) {
            output.z(serialDesc, 0, pVarArr[0], self.tokenList);
        }
        if (output.o(serialDesc, 1) || self.mimeTypeList != null) {
            output.z(serialDesc, 1, pVarArr[1], self.mimeTypeList);
        }
        if (output.o(serialDesc, 2) || self.checkSumList != null) {
            output.z(serialDesc, 2, pVarArr[2], self.checkSumList);
        }
        if (output.o(serialDesc, 3) || self.imageUrls != null) {
            output.z(serialDesc, 3, pVarArr[3], self.imageUrls);
        }
        if (output.o(serialDesc, 4) || self.thumbnailList != null) {
            output.z(serialDesc, 4, pVarArr[4], self.thumbnailList);
        }
        if (output.o(serialDesc, 5) || self.thumbnailWidthList != null) {
            output.z(serialDesc, 5, pVarArr[5], self.thumbnailWidthList);
        }
        if (output.o(serialDesc, 6) || self.thumbnailHeightList != null) {
            output.z(serialDesc, 6, pVarArr[6], self.thumbnailHeightList);
        }
        if (output.o(serialDesc, 7) || self.widthList != null) {
            output.z(serialDesc, 7, pVarArr[7], self.widthList);
        }
        if (output.o(serialDesc, 8) || self.heightList != null) {
            output.z(serialDesc, 8, pVarArr[8], self.heightList);
        }
        if (output.o(serialDesc, 9) || self.sizeList != null) {
            output.z(serialDesc, 9, pVarArr[9], self.sizeList);
        }
        if (!output.o(serialDesc, 10) && self.commentList == null) {
            return;
        }
        output.z(serialDesc, 10, pVarArr[10], self.commentList);
    }

    public final List<String> b() {
        return this.checkSumList;
    }

    public final List<String> c() {
        return this.commentList;
    }

    public final List<Integer> d() {
        return this.heightList;
    }

    public final List<String> e() {
        return this.imageUrls;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MultiPhotoAttachment)) {
            return false;
        }
        MultiPhotoAttachment multiPhotoAttachment = (MultiPhotoAttachment) other;
        return Intrinsics.e(this.tokenList, multiPhotoAttachment.tokenList) && Intrinsics.e(this.mimeTypeList, multiPhotoAttachment.mimeTypeList) && Intrinsics.e(this.checkSumList, multiPhotoAttachment.checkSumList) && Intrinsics.e(this.imageUrls, multiPhotoAttachment.imageUrls) && Intrinsics.e(this.thumbnailList, multiPhotoAttachment.thumbnailList) && Intrinsics.e(this.thumbnailWidthList, multiPhotoAttachment.thumbnailWidthList) && Intrinsics.e(this.thumbnailHeightList, multiPhotoAttachment.thumbnailHeightList) && Intrinsics.e(this.widthList, multiPhotoAttachment.widthList) && Intrinsics.e(this.heightList, multiPhotoAttachment.heightList) && Intrinsics.e(this.sizeList, multiPhotoAttachment.sizeList) && Intrinsics.e(this.commentList, multiPhotoAttachment.commentList);
    }

    public final List<String> f() {
        return this.mimeTypeList;
    }

    public final List<Long> g() {
        return this.sizeList;
    }

    public final List<Integer> h() {
        return this.thumbnailHeightList;
    }

    public int hashCode() {
        List<String> list = this.tokenList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.mimeTypeList;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.checkSumList;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<String> list4 = this.imageUrls;
        int iHashCode4 = (iHashCode3 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List<String> list5 = this.thumbnailList;
        int iHashCode5 = (iHashCode4 + (list5 == null ? 0 : list5.hashCode())) * 31;
        List<Integer> list6 = this.thumbnailWidthList;
        int iHashCode6 = (iHashCode5 + (list6 == null ? 0 : list6.hashCode())) * 31;
        List<Integer> list7 = this.thumbnailHeightList;
        int iHashCode7 = (iHashCode6 + (list7 == null ? 0 : list7.hashCode())) * 31;
        List<Integer> list8 = this.widthList;
        int iHashCode8 = (iHashCode7 + (list8 == null ? 0 : list8.hashCode())) * 31;
        List<Integer> list9 = this.heightList;
        int iHashCode9 = (iHashCode8 + (list9 == null ? 0 : list9.hashCode())) * 31;
        List<Long> list10 = this.sizeList;
        int iHashCode10 = (iHashCode9 + (list10 == null ? 0 : list10.hashCode())) * 31;
        List<String> list11 = this.commentList;
        return iHashCode10 + (list11 != null ? list11.hashCode() : 0);
    }

    public final List<String> i() {
        return this.thumbnailList;
    }

    public final List<Integer> j() {
        return this.thumbnailWidthList;
    }

    public final List<String> k() {
        return this.tokenList;
    }

    public final List<Integer> l() {
        return this.widthList;
    }

    public String toString() {
        return "MultiPhotoAttachment(tokenList=" + this.tokenList + ", mimeTypeList=" + this.mimeTypeList + ", checkSumList=" + this.checkSumList + ", imageUrls=" + this.imageUrls + ", thumbnailList=" + this.thumbnailList + ", thumbnailWidthList=" + this.thumbnailWidthList + ", thumbnailHeightList=" + this.thumbnailHeightList + ", widthList=" + this.widthList + ", heightList=" + this.heightList + ", sizeList=" + this.sizeList + ", commentList=" + this.commentList + ")";
    }

    public /* synthetic */ MultiPhotoAttachment(int i, List list, List list2, List list3, List list4, List list5, List list6, List list7, List list8, List list9, List list10, List list11, T0 t0) {
        if ((i & 1) == 0) {
            this.tokenList = null;
        } else {
            this.tokenList = list;
        }
        if ((i & 2) == 0) {
            this.mimeTypeList = null;
        } else {
            this.mimeTypeList = list2;
        }
        if ((i & 4) == 0) {
            this.checkSumList = null;
        } else {
            this.checkSumList = list3;
        }
        if ((i & 8) == 0) {
            this.imageUrls = null;
        } else {
            this.imageUrls = list4;
        }
        if ((i & 16) == 0) {
            this.thumbnailList = null;
        } else {
            this.thumbnailList = list5;
        }
        if ((i & 32) == 0) {
            this.thumbnailWidthList = null;
        } else {
            this.thumbnailWidthList = list6;
        }
        if ((i & 64) == 0) {
            this.thumbnailHeightList = null;
        } else {
            this.thumbnailHeightList = list7;
        }
        if ((i & EnumC2825b.GCM_TAG_BITS_LENGTH) == 0) {
            this.widthList = null;
        } else {
            this.widthList = list8;
        }
        if ((i & 256) == 0) {
            this.heightList = null;
        } else {
            this.heightList = list9;
        }
        if ((i & 512) == 0) {
            this.sizeList = null;
        } else {
            this.sizeList = list10;
        }
        if ((i & 1024) == 0) {
            this.commentList = null;
        } else {
            this.commentList = list11;
        }
    }

    public MultiPhotoAttachment(List<String> list, List<String> list2, List<String> list3, List<String> list4, List<String> list5, List<Integer> list6, List<Integer> list7, List<Integer> list8, List<Integer> list9, List<Long> list10, List<String> list11) {
        this.tokenList = list;
        this.mimeTypeList = list2;
        this.checkSumList = list3;
        this.imageUrls = list4;
        this.thumbnailList = list5;
        this.thumbnailWidthList = list6;
        this.thumbnailHeightList = list7;
        this.widthList = list8;
        this.heightList = list9;
        this.sizeList = list10;
        this.commentList = list11;
    }

    public /* synthetic */ MultiPhotoAttachment(List list, List list2, List list3, List list4, List list5, List list6, List list7, List list8, List list9, List list10, List list11, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list, (i & 2) != 0 ? null : list2, (i & 4) != 0 ? null : list3, (i & 8) != 0 ? null : list4, (i & 16) != 0 ? null : list5, (i & 32) != 0 ? null : list6, (i & 64) != 0 ? null : list7, (i & EnumC2825b.GCM_TAG_BITS_LENGTH) != 0 ? null : list8, (i & 256) != 0 ? null : list9, (i & 512) != 0 ? null : list10, (i & 1024) != 0 ? null : list11);
    }
}
