package com.kakao.talk.bubble.universal.data.dto;

import My0.o;
import Py0.d;
import Qy0.T0;
import Qy0.Y0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import xn.r;

/* JADX INFO: compiled from: UniversalTextConfigDataDto.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u0000 &2\u00020\u0001:\u0002\u001e&B1\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB?\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0017R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001f\u001a\u0004\b\u001e\u0010\u0017R(\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b!\u0010\"\u0012\u0004\b$\u0010%\u001a\u0004\b!\u0010#¨\u0006'"}, d2 = {"Lcom/kakao/talk/bubble/universal/data/dto/UniversalTextConfigDataDto;", "", "", "color", "align", "", "style", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "d", "(Lcom/kakao/talk/bubble/universal/data/dto/UniversalTextConfigDataDto;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "c", "Ljava/util/List;", "()Ljava/util/List;", "getStyle$annotations", "()V", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UniversalTextConfigDataDto {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int d = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String color;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String align;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final List<String> style;

    /* JADX INFO: compiled from: UniversalTextConfigDataDto.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/universal/data/dto/UniversalTextConfigDataDto$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/universal/data/dto/UniversalTextConfigDataDto;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<UniversalTextConfigDataDto> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public UniversalTextConfigDataDto() {
        this((String) null, (String) null, (List) null, 7, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void d(UniversalTextConfigDataDto self, d output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc, 0) || self.color != null) {
            output.z(serialDesc, 0, Y0.a, self.color);
        }
        if (output.o(serialDesc, 1) || self.align != null) {
            output.z(serialDesc, 1, Y0.a, self.align);
        }
        if (!output.o(serialDesc, 2) && self.style == null) {
            return;
        }
        output.z(serialDesc, 2, r.d, self.style);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAlign() {
        return this.align;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getColor() {
        return this.color;
    }

    public final List<String> c() {
        return this.style;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniversalTextConfigDataDto)) {
            return false;
        }
        UniversalTextConfigDataDto universalTextConfigDataDto = (UniversalTextConfigDataDto) other;
        return Intrinsics.e(this.color, universalTextConfigDataDto.color) && Intrinsics.e(this.align, universalTextConfigDataDto.align) && Intrinsics.e(this.style, universalTextConfigDataDto.style);
    }

    public int hashCode() {
        String str = this.color;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.align;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.style;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "UniversalTextConfigDataDto(color=" + this.color + ", align=" + this.align + ", style=" + this.style + ")";
    }

    public /* synthetic */ UniversalTextConfigDataDto(int i, String str, String str2, List list, T0 t0) {
        if ((i & 1) == 0) {
            this.color = null;
        } else {
            this.color = str;
        }
        if ((i & 2) == 0) {
            this.align = null;
        } else {
            this.align = str2;
        }
        if ((i & 4) == 0) {
            this.style = null;
        } else {
            this.style = list;
        }
    }

    public UniversalTextConfigDataDto(String str, String str2, List<String> list) {
        this.color = str;
        this.align = str2;
        this.style = list;
    }

    public /* synthetic */ UniversalTextConfigDataDto(String str, String str2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : list);
    }
}
