package com.kakao.talk.bubble.universal.data.model;

import My0.o;
import Py0.d;
import Qy0.T0;
import Qy0.Y0;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: UniversalChipData.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0002\u001f)B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tBC\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\u000eJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0018R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010 \u001a\u0004\b\"\u0010\u0018R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b#\u0010 \u0012\u0004\b$\u0010%\u001a\u0004\b#\u0010\u0018R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b!\u0010&\u0012\u0004\b(\u0010%\u001a\u0004\b\u001f\u0010'¨\u0006*"}, d2 = {"Lcom/kakao/talk/bubble/universal/data/model/UniversalChipData;", "", "", "t", "src", "srcId", "Lcom/kakao/talk/bubble/universal/data/model/UniversalLinkData;", "link", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/kakao/talk/bubble/universal/data/model/UniversalLinkData;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/kakao/talk/bubble/universal/data/model/UniversalLinkData;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "e", "(Lcom/kakao/talk/bubble/universal/data/model/UniversalChipData;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "d", "b", "c", "getSrcId$annotations", "()V", "Lcom/kakao/talk/bubble/universal/data/model/UniversalLinkData;", "()Lcom/kakao/talk/bubble/universal/data/model/UniversalLinkData;", "getLink$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UniversalChipData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int e = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String t;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String src;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final String srcId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final UniversalLinkData link;

    /* JADX INFO: compiled from: UniversalChipData.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/universal/data/model/UniversalChipData$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/universal/data/model/UniversalChipData;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<UniversalChipData> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public UniversalChipData() {
        this((String) null, (String) null, (String) null, (UniversalLinkData) null, 15, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void e(UniversalChipData self, d output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc, 0) || self.t != null) {
            output.z(serialDesc, 0, Y0.a, self.t);
        }
        if (output.o(serialDesc, 1) || self.src != null) {
            output.z(serialDesc, 1, Y0.a, self.src);
        }
        if (output.o(serialDesc, 2) || self.srcId != null) {
            output.z(serialDesc, 2, Y0.a, self.srcId);
        }
        if (!output.o(serialDesc, 3) && self.link == null) {
            return;
        }
        output.z(serialDesc, 3, xn.o.c, self.link);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final UniversalLinkData getLink() {
        return this.link;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getSrc() {
        return this.src;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getSrcId() {
        return this.srcId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getT() {
        return this.t;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniversalChipData)) {
            return false;
        }
        UniversalChipData universalChipData = (UniversalChipData) other;
        return Intrinsics.e(this.t, universalChipData.t) && Intrinsics.e(this.src, universalChipData.src) && Intrinsics.e(this.srcId, universalChipData.srcId) && Intrinsics.e(this.link, universalChipData.link);
    }

    public int hashCode() {
        String str = this.t;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.src;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.srcId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        UniversalLinkData universalLinkData = this.link;
        return iHashCode3 + (universalLinkData != null ? universalLinkData.hashCode() : 0);
    }

    public String toString() {
        return "UniversalChipData(t=" + this.t + ", src=" + this.src + ", srcId=" + this.srcId + ", link=" + this.link + ")";
    }

    public /* synthetic */ UniversalChipData(int i, String str, String str2, String str3, UniversalLinkData universalLinkData, T0 t0) {
        if ((i & 1) == 0) {
            this.t = null;
        } else {
            this.t = str;
        }
        if ((i & 2) == 0) {
            this.src = null;
        } else {
            this.src = str2;
        }
        if ((i & 4) == 0) {
            this.srcId = null;
        } else {
            this.srcId = str3;
        }
        if ((i & 8) == 0) {
            this.link = null;
        } else {
            this.link = universalLinkData;
        }
    }

    public UniversalChipData(String str, String str2, String str3, UniversalLinkData universalLinkData) {
        this.t = str;
        this.src = str2;
        this.srcId = str3;
        this.link = universalLinkData;
    }

    public /* synthetic */ UniversalChipData(String str, String str2, String str3, UniversalLinkData universalLinkData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : universalLinkData);
    }
}
