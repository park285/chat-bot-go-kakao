package com.kakao.talk.bubble.universal.data.dto;

import My0.o;
import Op.c;
import Py0.d;
import Qy0.T0;
import Qy0.Y0;
import iq.EnumC2825b;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import xn.n;
import xn.r;
import xn.t;

/* JADX INFO: compiled from: UniversalStyleDataDto.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b#\b\u0087\b\u0018\u0000 L2\u00020\u0001:\u0002-LBÍ\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0016\u0010\u0017BÁ\u0001\b\u0010\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u0016\u0010\u001cJ'\u0010#\u001a\u00020\"2\u0006\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010+\u001a\u00020*2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b+\u0010,R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u0010&R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b0\u0010.\u001a\u0004\b1\u0010&R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b1\u0010.\u001a\u0004\b\u0015\u0010&R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0015\u00102\u0012\u0004\b5\u00106\u001a\u0004\b3\u00104R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b7\u0010.\u001a\u0004\b8\u0010&R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b9\u0010.\u001a\u0004\b7\u0010&R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b:\u0010.\u001a\u0004\b;\u0010&R\"\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b<\u00102\u0012\u0004\b>\u00106\u001a\u0004\b=\u00104R\"\u0010\f\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b=\u00102\u0012\u0004\b@\u00106\u001a\u0004\b?\u00104R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b?\u0010.\u001a\u0004\b-\u0010&R(\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b3\u0010A\u0012\u0004\bD\u00106\u001a\u0004\bB\u0010CR\"\u0010\u0010\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b/\u00102\u0012\u0004\bE\u00106\u001a\u0004\b:\u00104R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b;\u0010.\u001a\u0004\b0\u0010&R\"\u0010\u0012\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bB\u00102\u0012\u0004\bF\u00106\u001a\u0004\b<\u00104R\"\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bG\u0010H\u0012\u0004\bJ\u00106\u001a\u0004\bG\u0010IR\"\u0010\u0015\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b8\u0010H\u0012\u0004\bK\u00106\u001a\u0004\b9\u0010I¨\u0006M"}, d2 = {"Lcom/kakao/talk/bubble/universal/data/dto/UniversalStyleDataDto;", "", "", "radius", "bdcolor", "bgcolor", "", "opacity", "type", "color", "size", "maxsize", "minsize", "align", "", "style", "maxline", "aspect", "maxratio", "Lcom/kakao/talk/bubble/universal/data/dto/UniversalTextConfigDataDto;", "t", "d", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;Ljava/util/List;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Float;Lcom/kakao/talk/bubble/universal/data/dto/UniversalTextConfigDataDto;Lcom/kakao/talk/bubble/universal/data/dto/UniversalTextConfigDataDto;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/String;Ljava/util/List;Ljava/lang/Float;Ljava/lang/String;Ljava/lang/Float;Lcom/kakao/talk/bubble/universal/data/dto/UniversalTextConfigDataDto;Lcom/kakao/talk/bubble/universal/data/dto/UniversalTextConfigDataDto;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "q", "(Lcom/kakao/talk/bubble/universal/data/dto/UniversalStyleDataDto;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "l", "b", "c", "Ljava/lang/Float;", "k", "()Ljava/lang/Float;", "getOpacity$annotations", "()V", "e", "p", "f", "g", "m", "h", "i", "getMaxsize$annotations", "j", "getMinsize$annotations", "Ljava/util/List;", "n", "()Ljava/util/List;", "getStyle$annotations", "getMaxline$annotations", "getMaxratio$annotations", "o", "Lcom/kakao/talk/bubble/universal/data/dto/UniversalTextConfigDataDto;", "()Lcom/kakao/talk/bubble/universal/data/dto/UniversalTextConfigDataDto;", "getT$annotations", "getD$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UniversalStyleDataDto {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int q = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String radius;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String bdcolor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final String bgcolor;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final Float opacity;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final String type;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final String color;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final String size;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public final Float maxsize;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final Float minsize;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public final String align;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public final List<String> style;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    public final Float maxline;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    public final String aspect;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    public final Float maxratio;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
    public final UniversalTextConfigDataDto t;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
    public final UniversalTextConfigDataDto d;

    /* JADX INFO: compiled from: UniversalStyleDataDto.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/universal/data/dto/UniversalStyleDataDto$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/universal/data/dto/UniversalStyleDataDto;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<UniversalStyleDataDto> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public UniversalStyleDataDto() {
        this((String) null, (String) null, (String) null, (Float) null, (String) null, (String) null, (String) null, (Float) null, (Float) null, (String) null, (List) null, (Float) null, (String) null, (Float) null, (UniversalTextConfigDataDto) null, (UniversalTextConfigDataDto) null, 65535, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void q(UniversalStyleDataDto self, d output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc, 0) || self.radius != null) {
            output.z(serialDesc, 0, Y0.a, self.radius);
        }
        if (output.o(serialDesc, 1) || self.bdcolor != null) {
            output.z(serialDesc, 1, Y0.a, self.bdcolor);
        }
        if (output.o(serialDesc, 2) || self.bgcolor != null) {
            output.z(serialDesc, 2, Y0.a, self.bgcolor);
        }
        if (output.o(serialDesc, 3) || self.opacity != null) {
            output.z(serialDesc, 3, n.e, self.opacity);
        }
        if (output.o(serialDesc, 4) || self.type != null) {
            output.z(serialDesc, 4, Y0.a, self.type);
        }
        if (output.o(serialDesc, 5) || self.color != null) {
            output.z(serialDesc, 5, Y0.a, self.color);
        }
        if (output.o(serialDesc, 6) || self.size != null) {
            output.z(serialDesc, 6, Y0.a, self.size);
        }
        if (output.o(serialDesc, 7) || self.maxsize != null) {
            output.z(serialDesc, 7, n.e, self.maxsize);
        }
        if (output.o(serialDesc, 8) || self.minsize != null) {
            output.z(serialDesc, 8, n.e, self.minsize);
        }
        if (output.o(serialDesc, 9) || self.align != null) {
            output.z(serialDesc, 9, Y0.a, self.align);
        }
        if (output.o(serialDesc, 10) || self.style != null) {
            output.z(serialDesc, 10, r.d, self.style);
        }
        if (output.o(serialDesc, 11) || self.maxline != null) {
            output.z(serialDesc, 11, n.e, self.maxline);
        }
        if (output.o(serialDesc, 12) || self.aspect != null) {
            output.z(serialDesc, 12, Y0.a, self.aspect);
        }
        if (output.o(serialDesc, 13) || self.maxratio != null) {
            output.z(serialDesc, 13, n.e, self.maxratio);
        }
        if (output.o(serialDesc, 14) || self.t != null) {
            output.z(serialDesc, 14, t.c, self.t);
        }
        if (!output.o(serialDesc, 15) && self.d == null) {
            return;
        }
        output.z(serialDesc, 15, t.c, self.d);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAlign() {
        return this.align;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getAspect() {
        return this.aspect;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getBdcolor() {
        return this.bdcolor;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getBgcolor() {
        return this.bgcolor;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getColor() {
        return this.color;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniversalStyleDataDto)) {
            return false;
        }
        UniversalStyleDataDto universalStyleDataDto = (UniversalStyleDataDto) other;
        return Intrinsics.e(this.radius, universalStyleDataDto.radius) && Intrinsics.e(this.bdcolor, universalStyleDataDto.bdcolor) && Intrinsics.e(this.bgcolor, universalStyleDataDto.bgcolor) && Intrinsics.e(this.opacity, universalStyleDataDto.opacity) && Intrinsics.e(this.type, universalStyleDataDto.type) && Intrinsics.e(this.color, universalStyleDataDto.color) && Intrinsics.e(this.size, universalStyleDataDto.size) && Intrinsics.e(this.maxsize, universalStyleDataDto.maxsize) && Intrinsics.e(this.minsize, universalStyleDataDto.minsize) && Intrinsics.e(this.align, universalStyleDataDto.align) && Intrinsics.e(this.style, universalStyleDataDto.style) && Intrinsics.e(this.maxline, universalStyleDataDto.maxline) && Intrinsics.e(this.aspect, universalStyleDataDto.aspect) && Intrinsics.e(this.maxratio, universalStyleDataDto.maxratio) && Intrinsics.e(this.t, universalStyleDataDto.t) && Intrinsics.e(this.d, universalStyleDataDto.d);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final UniversalTextConfigDataDto getD() {
        return this.d;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Float getMaxline() {
        return this.maxline;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final Float getMaxratio() {
        return this.maxratio;
    }

    public int hashCode() {
        String str = this.radius;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.bdcolor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.bgcolor;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Float f = this.opacity;
        int iHashCode4 = (iHashCode3 + (f == null ? 0 : f.hashCode())) * 31;
        String str4 = this.type;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.color;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.size;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Float f2 = this.maxsize;
        int iHashCode8 = (iHashCode7 + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.minsize;
        int iHashCode9 = (iHashCode8 + (f3 == null ? 0 : f3.hashCode())) * 31;
        String str7 = this.align;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        List<String> list = this.style;
        int iHashCode11 = (iHashCode10 + (list == null ? 0 : list.hashCode())) * 31;
        Float f4 = this.maxline;
        int iHashCode12 = (iHashCode11 + (f4 == null ? 0 : f4.hashCode())) * 31;
        String str8 = this.aspect;
        int iHashCode13 = (iHashCode12 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Float f5 = this.maxratio;
        int iHashCode14 = (iHashCode13 + (f5 == null ? 0 : f5.hashCode())) * 31;
        UniversalTextConfigDataDto universalTextConfigDataDto = this.t;
        int iHashCode15 = (iHashCode14 + (universalTextConfigDataDto == null ? 0 : universalTextConfigDataDto.hashCode())) * 31;
        UniversalTextConfigDataDto universalTextConfigDataDto2 = this.d;
        return iHashCode15 + (universalTextConfigDataDto2 != null ? universalTextConfigDataDto2.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final Float getMaxsize() {
        return this.maxsize;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final Float getMinsize() {
        return this.minsize;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final Float getOpacity() {
        return this.opacity;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getRadius() {
        return this.radius;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getSize() {
        return this.size;
    }

    public final List<String> n() {
        return this.style;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final UniversalTextConfigDataDto getT() {
        return this.t;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public String toString() {
        return "UniversalStyleDataDto(radius=" + this.radius + ", bdcolor=" + this.bdcolor + ", bgcolor=" + this.bgcolor + ", opacity=" + this.opacity + ", type=" + this.type + ", color=" + this.color + ", size=" + this.size + ", maxsize=" + this.maxsize + ", minsize=" + this.minsize + ", align=" + this.align + ", style=" + this.style + ", maxline=" + this.maxline + ", aspect=" + this.aspect + ", maxratio=" + this.maxratio + ", t=" + this.t + ", d=" + this.d + ")";
    }

    public /* synthetic */ UniversalStyleDataDto(int i, String str, String str2, String str3, Float f, String str4, String str5, String str6, Float f2, Float f3, String str7, List list, Float f4, String str8, Float f5, UniversalTextConfigDataDto universalTextConfigDataDto, UniversalTextConfigDataDto universalTextConfigDataDto2, T0 t0) {
        if ((i & 1) == 0) {
            this.radius = null;
        } else {
            this.radius = str;
        }
        if ((i & 2) == 0) {
            this.bdcolor = null;
        } else {
            this.bdcolor = str2;
        }
        if ((i & 4) == 0) {
            this.bgcolor = null;
        } else {
            this.bgcolor = str3;
        }
        if ((i & 8) == 0) {
            this.opacity = null;
        } else {
            this.opacity = f;
        }
        if ((i & 16) == 0) {
            this.type = null;
        } else {
            this.type = str4;
        }
        if ((i & 32) == 0) {
            this.color = null;
        } else {
            this.color = str5;
        }
        if ((i & 64) == 0) {
            this.size = null;
        } else {
            this.size = str6;
        }
        if ((i & EnumC2825b.GCM_TAG_BITS_LENGTH) == 0) {
            this.maxsize = null;
        } else {
            this.maxsize = f2;
        }
        if ((i & 256) == 0) {
            this.minsize = null;
        } else {
            this.minsize = f3;
        }
        if ((i & 512) == 0) {
            this.align = null;
        } else {
            this.align = str7;
        }
        if ((i & 1024) == 0) {
            this.style = null;
        } else {
            this.style = list;
        }
        if ((i & 2048) == 0) {
            this.maxline = null;
        } else {
            this.maxline = f4;
        }
        if ((i & 4096) == 0) {
            this.aspect = null;
        } else {
            this.aspect = str8;
        }
        if ((i & 8192) == 0) {
            this.maxratio = null;
        } else {
            this.maxratio = f5;
        }
        if ((i & c.DELETED_ALL_CHAT_TYPE) == 0) {
            this.t = null;
        } else {
            this.t = universalTextConfigDataDto;
        }
        if ((i & c.OPENLINK_ILLEGAL_BLIND) == 0) {
            this.d = null;
        } else {
            this.d = universalTextConfigDataDto2;
        }
    }

    public UniversalStyleDataDto(String str, String str2, String str3, Float f, String str4, String str5, String str6, Float f2, Float f3, String str7, List<String> list, Float f4, String str8, Float f5, UniversalTextConfigDataDto universalTextConfigDataDto, UniversalTextConfigDataDto universalTextConfigDataDto2) {
        this.radius = str;
        this.bdcolor = str2;
        this.bgcolor = str3;
        this.opacity = f;
        this.type = str4;
        this.color = str5;
        this.size = str6;
        this.maxsize = f2;
        this.minsize = f3;
        this.align = str7;
        this.style = list;
        this.maxline = f4;
        this.aspect = str8;
        this.maxratio = f5;
        this.t = universalTextConfigDataDto;
        this.d = universalTextConfigDataDto2;
    }

    public /* synthetic */ UniversalStyleDataDto(String str, String str2, String str3, Float f, String str4, String str5, String str6, Float f2, Float f3, String str7, List list, Float f4, String str8, Float f5, UniversalTextConfigDataDto universalTextConfigDataDto, UniversalTextConfigDataDto universalTextConfigDataDto2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : f, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : str6, (i & EnumC2825b.GCM_TAG_BITS_LENGTH) != 0 ? null : f2, (i & 256) != 0 ? null : f3, (i & 512) != 0 ? null : str7, (i & 1024) != 0 ? null : list, (i & 2048) != 0 ? null : f4, (i & 4096) != 0 ? null : str8, (i & 8192) != 0 ? null : f5, (i & c.DELETED_ALL_CHAT_TYPE) != 0 ? null : universalTextConfigDataDto, (i & c.OPENLINK_ILLEGAL_BLIND) != 0 ? null : universalTextConfigDataDto2);
    }
}
