package com.kakao.talk.bubble.alimtalk.model;

import My0.o;
import Op.c;
import Py0.d;
import Qy0.T0;
import Qy0.Y0;
import Qy0.i;
import com.kakao.talk.bubble.leverage.model.component.AlimtalkHeader;
import com.kakao.talk.bubble.leverage.model.component.Link;
import iq.EnumC2825b;
import kotlin.KotlinVersion;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import ry0.C1072I;

/* JADX INFO: compiled from: AlimtalkInfo.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\bK\b\u0087\b\u0018\u0000 k2\u00020\u0001:\u00020kB¹\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016B¯\u0001\b\u0010\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u0015\u0010\u001bJ'\u0010\"\u001a\u00020!2\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0001¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\u000e¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u000e¢\u0006\u0004\b&\u0010%J\r\u0010'\u001a\u00020\u000e¢\u0006\u0004\b'\u0010%J\r\u0010(\u001a\u00020\u000e¢\u0006\u0004\b(\u0010%J\u0010\u0010)\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b+\u0010,J\u001a\u0010.\u001a\u00020\u000e2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b.\u0010/R*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b0\u00101\u0012\u0004\b5\u00106\u001a\u0004\b2\u0010*\"\u0004\b3\u00104R*\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b7\u00101\u0012\u0004\b:\u00106\u001a\u0004\b8\u0010*\"\u0004\b9\u00104R*\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b;\u00101\u0012\u0004\b>\u00106\u001a\u0004\b<\u0010*\"\u0004\b=\u00104R*\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b?\u00101\u0012\u0004\bA\u00106\u001a\u0004\b;\u0010*\"\u0004\b@\u00104R*\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b8\u00101\u0012\u0004\bD\u00106\u001a\u0004\bB\u0010*\"\u0004\bC\u00104R*\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bE\u00101\u0012\u0004\bH\u00106\u001a\u0004\bF\u0010*\"\u0004\bG\u00104R*\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b<\u00101\u0012\u0004\bJ\u00106\u001a\u0004\b7\u0010*\"\u0004\bI\u00104R*\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bB\u00101\u0012\u0004\bM\u00106\u001a\u0004\bK\u0010*\"\u0004\bL\u00104R*\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bF\u00101\u0012\u0004\bP\u00106\u001a\u0004\bN\u0010*\"\u0004\bO\u00104R*\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b2\u00101\u0012\u0004\bS\u00106\u001a\u0004\bQ\u0010*\"\u0004\bR\u00104R*\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bT\u00101\u0012\u0004\bV\u00106\u001a\u0004\bT\u0010*\"\u0004\bU\u00104R*\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b'\u0010W\u0012\u0004\b[\u00106\u001a\u0004\bE\u0010X\"\u0004\bY\u0010ZR(\u0010\u0010\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\\\u0010]\u0012\u0004\b`\u00106\u001a\u0004\b\\\u0010%\"\u0004\b^\u0010_R*\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b(\u0010a\u0012\u0004\be\u00106\u001a\u0004\b?\u0010b\"\u0004\bc\u0010dR*\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b&\u0010f\u0012\u0004\bj\u00106\u001a\u0004\b0\u0010g\"\u0004\bh\u0010i¨\u0006l"}, d2 = {"Lcom/kakao/talk/bubble/alimtalk/model/AlimtalkInfo;", "", "", "type", "message", "serviceId", "docId", "subDocId", "tagDocId", "clientVersion", "vi", "vw", "vm", "vendor", "", "pc", "isLock", "Lcom/kakao/talk/bubble/leverage/model/component/Link;", "link", "Lcom/kakao/talk/bubble/leverage/model/component/AlimtalkHeader;", "almh", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;ZLcom/kakao/talk/bubble/leverage/model/component/Link;Lcom/kakao/talk/bubble/leverage/model/component/AlimtalkHeader;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;ZLcom/kakao/talk/bubble/leverage/model/component/Link;Lcom/kakao/talk/bubble/leverage/model/component/AlimtalkHeader;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "r", "(Lcom/kakao/talk/bubble/alimtalk/model/AlimtalkInfo;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "p", "()Z", "o", "l", "n", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "j", "q", "(Ljava/lang/String;)V", "getType$annotations", "()V", "b", "e", "setMessage", "getMessage$annotations", "c", "g", "setServiceId", "getServiceId$annotations", "d", "setDocId", "getDocId$annotations", "h", "setSubDocId", "getSubDocId$annotations", "f", "i", "setTagDocId", "getTagDocId$annotations", "setClientVersion", "getClientVersion$annotations", "getVi", "setVi", "getVi$annotations", "getVw", "setVw", "getVw$annotations", "getVm", "setVm", "getVm$annotations", "k", "setVendor", "getVendor$annotations", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "setPc", "(Ljava/lang/Boolean;)V", "getPc$annotations", "m", "Z", "setLock", "(Z)V", "isLock$annotations", "Lcom/kakao/talk/bubble/leverage/model/component/Link;", "()Lcom/kakao/talk/bubble/leverage/model/component/Link;", "setLink", "(Lcom/kakao/talk/bubble/leverage/model/component/Link;)V", "getLink$annotations", "Lcom/kakao/talk/bubble/leverage/model/component/AlimtalkHeader;", "()Lcom/kakao/talk/bubble/leverage/model/component/AlimtalkHeader;", "setAlmh", "(Lcom/kakao/talk/bubble/leverage/model/component/AlimtalkHeader;)V", "getAlmh$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final /* data */ class AlimtalkInfo {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int p = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public String type;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public String message;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public String serviceId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public String docId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public String subDocId;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public String tagDocId;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public String clientVersion;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public String vi;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public String vw;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public String vm;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public String vendor;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    public Boolean pc;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    public boolean isLock;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    public Link link;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
    public AlimtalkHeader almh;

    /* JADX INFO: compiled from: AlimtalkInfo.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/alimtalk/model/AlimtalkInfo$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/alimtalk/model/AlimtalkInfo;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<AlimtalkInfo> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public AlimtalkInfo() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Boolean) null, false, (Link) null, (AlimtalkHeader) null, 32767, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void r(AlimtalkInfo self, d output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc, 0) || self.type != null) {
            output.z(serialDesc, 0, Y0.a, self.type);
        }
        if (output.o(serialDesc, 1) || self.message != null) {
            output.z(serialDesc, 1, Y0.a, self.message);
        }
        if (output.o(serialDesc, 2) || self.serviceId != null) {
            output.z(serialDesc, 2, Y0.a, self.serviceId);
        }
        if (output.o(serialDesc, 3) || self.docId != null) {
            output.z(serialDesc, 3, Y0.a, self.docId);
        }
        if (output.o(serialDesc, 4) || self.subDocId != null) {
            output.z(serialDesc, 4, Y0.a, self.subDocId);
        }
        if (output.o(serialDesc, 5) || self.tagDocId != null) {
            output.z(serialDesc, 5, Y0.a, self.tagDocId);
        }
        if (output.o(serialDesc, 6) || self.clientVersion != null) {
            output.z(serialDesc, 6, Y0.a, self.clientVersion);
        }
        if (output.o(serialDesc, 7) || self.vi != null) {
            output.z(serialDesc, 7, Y0.a, self.vi);
        }
        if (output.o(serialDesc, 8) || self.vw != null) {
            output.z(serialDesc, 8, Y0.a, self.vw);
        }
        if (output.o(serialDesc, 9) || self.vm != null) {
            output.z(serialDesc, 9, Y0.a, self.vm);
        }
        if (output.o(serialDesc, 10) || self.vendor != null) {
            output.z(serialDesc, 10, Y0.a, self.vendor);
        }
        if (output.o(serialDesc, 11) || !Intrinsics.e(self.pc, Boolean.TRUE)) {
            output.z(serialDesc, 11, i.a, self.pc);
        }
        if (output.o(serialDesc, 12) || self.isLock) {
            output.m(serialDesc, 12, self.isLock);
        }
        if (output.o(serialDesc, 13) || self.link != null) {
            output.z(serialDesc, 13, Link.a.a, self.link);
        }
        if (!output.o(serialDesc, 14) && self.almh == null) {
            return;
        }
        output.z(serialDesc, 14, AlimtalkHeader.a.a, self.almh);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final AlimtalkHeader getAlmh() {
        return this.almh;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getClientVersion() {
        return this.clientVersion;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getDocId() {
        return this.docId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Link getLink() {
        return this.link;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AlimtalkInfo)) {
            return false;
        }
        AlimtalkInfo alimtalkInfo = (AlimtalkInfo) other;
        return Intrinsics.e(this.type, alimtalkInfo.type) && Intrinsics.e(this.message, alimtalkInfo.message) && Intrinsics.e(this.serviceId, alimtalkInfo.serviceId) && Intrinsics.e(this.docId, alimtalkInfo.docId) && Intrinsics.e(this.subDocId, alimtalkInfo.subDocId) && Intrinsics.e(this.tagDocId, alimtalkInfo.tagDocId) && Intrinsics.e(this.clientVersion, alimtalkInfo.clientVersion) && Intrinsics.e(this.vi, alimtalkInfo.vi) && Intrinsics.e(this.vw, alimtalkInfo.vw) && Intrinsics.e(this.vm, alimtalkInfo.vm) && Intrinsics.e(this.vendor, alimtalkInfo.vendor) && Intrinsics.e(this.pc, alimtalkInfo.pc) && this.isLock == alimtalkInfo.isLock && Intrinsics.e(this.link, alimtalkInfo.link) && Intrinsics.e(this.almh, alimtalkInfo.almh);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Boolean getPc() {
        return this.pc;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getServiceId() {
        return this.serviceId;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getSubDocId() {
        return this.subDocId;
    }

    public int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.message;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.serviceId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.docId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.subDocId;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.tagDocId;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.clientVersion;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.vi;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.vw;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.vm;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.vendor;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        Boolean bool = this.pc;
        int iHashCode12 = (((iHashCode11 + (bool == null ? 0 : bool.hashCode())) * 31) + Boolean.hashCode(this.isLock)) * 31;
        Link link = this.link;
        int iHashCode13 = (iHashCode12 + (link == null ? 0 : link.hashCode())) * 31;
        AlimtalkHeader alimtalkHeader = this.almh;
        return iHashCode13 + (alimtalkHeader != null ? alimtalkHeader.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getTagDocId() {
        return this.tagDocId;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getVendor() {
        return this.vendor;
    }

    public final boolean l() {
        String str = this.message;
        if (str != null && !StringsKt__StringsKt.z0(str)) {
            return true;
        }
        Link link = this.link;
        return link != null ? link.isValid() : false;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final boolean getIsLock() {
        return this.isLock;
    }

    public final boolean n() {
        return Intrinsics.e(this.pc, Boolean.TRUE);
    }

    public final boolean o() {
        Object objB;
        KotlinVersion kotlinVersionA = C1072I.a("26.2.1");
        try {
            Result.Companion companion = Result.D;
            String str = this.clientVersion;
            objB = Result.b(str != null ? C1072I.a(str) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.D;
            objB = Result.b(ResultKt.a(th));
        }
        KotlinVersion kotlinVersion = (KotlinVersion) (Result.g(objB) ? null : objB);
        return kotlinVersion == null || kotlinVersionA.a(kotlinVersion) >= 0;
    }

    public final boolean p() {
        String str;
        String str2;
        String str3 = this.type;
        return (str3 == null || StringsKt__StringsKt.z0(str3) || (str = this.serviceId) == null || StringsKt__StringsKt.z0(str) || (str2 = this.clientVersion) == null || StringsKt__StringsKt.z0(str2)) ? false : true;
    }

    public final void q(String str) {
        this.type = str;
    }

    public String toString() {
        return "AlimtalkInfo(type=" + this.type + ", message=" + this.message + ", serviceId=" + this.serviceId + ", docId=" + this.docId + ", subDocId=" + this.subDocId + ", tagDocId=" + this.tagDocId + ", clientVersion=" + this.clientVersion + ", vi=" + this.vi + ", vw=" + this.vw + ", vm=" + this.vm + ", vendor=" + this.vendor + ", pc=" + this.pc + ", isLock=" + this.isLock + ", link=" + this.link + ", almh=" + this.almh + ")";
    }

    public /* synthetic */ AlimtalkInfo(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, Boolean bool, boolean z, Link link, AlimtalkHeader alimtalkHeader, T0 t0) {
        if ((i & 1) == 0) {
            this.type = null;
        } else {
            this.type = str;
        }
        if ((i & 2) == 0) {
            this.message = null;
        } else {
            this.message = str2;
        }
        if ((i & 4) == 0) {
            this.serviceId = null;
        } else {
            this.serviceId = str3;
        }
        if ((i & 8) == 0) {
            this.docId = null;
        } else {
            this.docId = str4;
        }
        if ((i & 16) == 0) {
            this.subDocId = null;
        } else {
            this.subDocId = str5;
        }
        if ((i & 32) == 0) {
            this.tagDocId = null;
        } else {
            this.tagDocId = str6;
        }
        if ((i & 64) == 0) {
            this.clientVersion = null;
        } else {
            this.clientVersion = str7;
        }
        if ((i & EnumC2825b.GCM_TAG_BITS_LENGTH) == 0) {
            this.vi = null;
        } else {
            this.vi = str8;
        }
        if ((i & 256) == 0) {
            this.vw = null;
        } else {
            this.vw = str9;
        }
        if ((i & 512) == 0) {
            this.vm = null;
        } else {
            this.vm = str10;
        }
        if ((i & 1024) == 0) {
            this.vendor = null;
        } else {
            this.vendor = str11;
        }
        if ((i & 2048) == 0) {
            this.pc = Boolean.TRUE;
        } else {
            this.pc = bool;
        }
        this.isLock = (i & 4096) == 0 ? false : z;
        if ((i & 8192) == 0) {
            this.link = null;
        } else {
            this.link = link;
        }
        if ((i & c.DELETED_ALL_CHAT_TYPE) == 0) {
            this.almh = null;
        } else {
            this.almh = alimtalkHeader;
        }
    }

    public AlimtalkInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, Boolean bool, boolean z, Link link, AlimtalkHeader alimtalkHeader) {
        this.type = str;
        this.message = str2;
        this.serviceId = str3;
        this.docId = str4;
        this.subDocId = str5;
        this.tagDocId = str6;
        this.clientVersion = str7;
        this.vi = str8;
        this.vw = str9;
        this.vm = str10;
        this.vendor = str11;
        this.pc = bool;
        this.isLock = z;
        this.link = link;
        this.almh = alimtalkHeader;
    }

    public /* synthetic */ AlimtalkInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, Boolean bool, boolean z, Link link, AlimtalkHeader alimtalkHeader, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7, (i & EnumC2825b.GCM_TAG_BITS_LENGTH) != 0 ? null : str8, (i & 256) != 0 ? null : str9, (i & 512) != 0 ? null : str10, (i & 1024) != 0 ? null : str11, (i & 2048) != 0 ? Boolean.TRUE : bool, (i & 4096) != 0 ? false : z, (i & 8192) != 0 ? null : link, (i & c.DELETED_ALL_CHAT_TYPE) != 0 ? null : alimtalkHeader);
    }
}
