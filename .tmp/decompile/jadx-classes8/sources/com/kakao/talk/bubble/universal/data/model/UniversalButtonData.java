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
import xn.f;

/* JADX INFO: compiled from: UniversalButtonData.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001c\b\u0087\b\u0018\u0000 32\u00020\u0001:\u0002\"3B[\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rBa\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\f\u0010\u0012J'\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010 \u001a\u00020\n2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u001cR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b%\u0010#\u001a\u0004\b&\u0010\u001cR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b'\u0010#\u0012\u0004\b(\u0010)\u001a\u0004\b\"\u0010\u001cR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b*\u0010#\u0012\u0004\b,\u0010)\u001a\u0004\b+\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010#\u001a\u0004\b%\u0010\u001cR\"\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b+\u0010-\u0012\u0004\b/\u0010)\u001a\u0004\b*\u0010.R\"\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b$\u00100\u0012\u0004\b2\u0010)\u001a\u0004\b'\u00101¨\u00064"}, d2 = {"Lcom/kakao/talk/bubble/universal/data/model/UniversalButtonData;", "", "", "txt", "src", "darkSrc", "srcId", "display", "Lcom/kakao/talk/bubble/universal/data/model/UniversalLinkData;", "link", "", "highlight", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/kakao/talk/bubble/universal/data/model/UniversalLinkData;Ljava/lang/Boolean;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/kakao/talk/bubble/universal/data/model/UniversalLinkData;Ljava/lang/Boolean;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "h", "(Lcom/kakao/talk/bubble/universal/data/model/UniversalButtonData;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "g", "b", "e", "c", "getDarkSrc$annotations", "()V", "d", "f", "getSrcId$annotations", "Lcom/kakao/talk/bubble/universal/data/model/UniversalLinkData;", "()Lcom/kakao/talk/bubble/universal/data/model/UniversalLinkData;", "getLink$annotations", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "getHighlight$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UniversalButtonData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int h = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String txt;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String src;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final String darkSrc;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final String srcId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final String display;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final UniversalLinkData link;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final Boolean highlight;

    /* JADX INFO: compiled from: UniversalButtonData.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/universal/data/model/UniversalButtonData$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/universal/data/model/UniversalButtonData;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<UniversalButtonData> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public UniversalButtonData() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (UniversalLinkData) null, (Boolean) null, 127, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void h(UniversalButtonData self, d output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc, 0) || self.txt != null) {
            output.z(serialDesc, 0, Y0.a, self.txt);
        }
        if (output.o(serialDesc, 1) || self.src != null) {
            output.z(serialDesc, 1, Y0.a, self.src);
        }
        if (output.o(serialDesc, 2) || self.darkSrc != null) {
            output.z(serialDesc, 2, Y0.a, self.darkSrc);
        }
        if (output.o(serialDesc, 3) || self.srcId != null) {
            output.z(serialDesc, 3, Y0.a, self.srcId);
        }
        if (output.o(serialDesc, 4) || self.display != null) {
            output.z(serialDesc, 4, Y0.a, self.display);
        }
        if (output.o(serialDesc, 5) || self.link != null) {
            output.z(serialDesc, 5, xn.o.c, self.link);
        }
        if (!output.o(serialDesc, 6) && self.highlight == null) {
            return;
        }
        output.z(serialDesc, 6, f.e, self.highlight);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getDarkSrc() {
        return this.darkSrc;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getDisplay() {
        return this.display;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Boolean getHighlight() {
        return this.highlight;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final UniversalLinkData getLink() {
        return this.link;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getSrc() {
        return this.src;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniversalButtonData)) {
            return false;
        }
        UniversalButtonData universalButtonData = (UniversalButtonData) other;
        return Intrinsics.e(this.txt, universalButtonData.txt) && Intrinsics.e(this.src, universalButtonData.src) && Intrinsics.e(this.darkSrc, universalButtonData.darkSrc) && Intrinsics.e(this.srcId, universalButtonData.srcId) && Intrinsics.e(this.display, universalButtonData.display) && Intrinsics.e(this.link, universalButtonData.link) && Intrinsics.e(this.highlight, universalButtonData.highlight);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getSrcId() {
        return this.srcId;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getTxt() {
        return this.txt;
    }

    public int hashCode() {
        String str = this.txt;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.src;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.darkSrc;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.srcId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.display;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        UniversalLinkData universalLinkData = this.link;
        int iHashCode6 = (iHashCode5 + (universalLinkData == null ? 0 : universalLinkData.hashCode())) * 31;
        Boolean bool = this.highlight;
        return iHashCode6 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "UniversalButtonData(txt=" + this.txt + ", src=" + this.src + ", darkSrc=" + this.darkSrc + ", srcId=" + this.srcId + ", display=" + this.display + ", link=" + this.link + ", highlight=" + this.highlight + ")";
    }

    public /* synthetic */ UniversalButtonData(int i, String str, String str2, String str3, String str4, String str5, UniversalLinkData universalLinkData, Boolean bool, T0 t0) {
        if ((i & 1) == 0) {
            this.txt = null;
        } else {
            this.txt = str;
        }
        if ((i & 2) == 0) {
            this.src = null;
        } else {
            this.src = str2;
        }
        if ((i & 4) == 0) {
            this.darkSrc = null;
        } else {
            this.darkSrc = str3;
        }
        if ((i & 8) == 0) {
            this.srcId = null;
        } else {
            this.srcId = str4;
        }
        if ((i & 16) == 0) {
            this.display = null;
        } else {
            this.display = str5;
        }
        if ((i & 32) == 0) {
            this.link = null;
        } else {
            this.link = universalLinkData;
        }
        if ((i & 64) == 0) {
            this.highlight = null;
        } else {
            this.highlight = bool;
        }
    }

    public UniversalButtonData(String str, String str2, String str3, String str4, String str5, UniversalLinkData universalLinkData, Boolean bool) {
        this.txt = str;
        this.src = str2;
        this.darkSrc = str3;
        this.srcId = str4;
        this.display = str5;
        this.link = universalLinkData;
        this.highlight = bool;
    }

    public /* synthetic */ UniversalButtonData(String str, String str2, String str3, String str4, String str5, UniversalLinkData universalLinkData, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : universalLinkData, (i & 64) != 0 ? null : bool);
    }
}
