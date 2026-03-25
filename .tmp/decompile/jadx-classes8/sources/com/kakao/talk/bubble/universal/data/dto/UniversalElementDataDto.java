package com.kakao.talk.bubble.universal.data.dto;

import My0.o;
import Py0.d;
import Qy0.T0;
import Qy0.Y0;
import com.kakao.talk.bubble.universal.data.dto.UniversalLayoutDataDto;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import xn.j;

/* JADX INFO: compiled from: UniversalElementDataDto.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u0000 ,2\u00020\u0001:\u0002 ,B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nBE\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000fJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b \u0010!\u0012\u0004\b#\u0010$\u001a\u0004\b\"\u0010\u0019R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b%\u0010&\u0012\u0004\b(\u0010$\u001a\u0004\b%\u0010'R.\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\"\u0010)\u0012\u0004\b+\u0010$\u001a\u0004\b \u0010*¨\u0006-"}, d2 = {"Lcom/kakao/talk/bubble/universal/data/dto/UniversalElementDataDto;", "", "", "tid", "Lcom/kakao/talk/bubble/universal/data/dto/UniversalLayoutDataDto;", "ld", "", "Lcom/kakao/talk/bubble/universal/data/dto/UniversalContentDataDto;", "cd", "<init>", "(Ljava/lang/String;Lcom/kakao/talk/bubble/universal/data/dto/UniversalLayoutDataDto;Ljava/util/Map;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/String;Lcom/kakao/talk/bubble/universal/data/dto/UniversalLayoutDataDto;Ljava/util/Map;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "d", "(Lcom/kakao/talk/bubble/universal/data/dto/UniversalElementDataDto;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", "getTid$annotations", "()V", "b", "Lcom/kakao/talk/bubble/universal/data/dto/UniversalLayoutDataDto;", "()Lcom/kakao/talk/bubble/universal/data/dto/UniversalLayoutDataDto;", "getLd$annotations", "Ljava/util/Map;", "()Ljava/util/Map;", "getCd$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UniversalElementDataDto {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int d = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String tid;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final UniversalLayoutDataDto ld;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final Map<String, UniversalContentDataDto> cd;

    /* JADX INFO: compiled from: UniversalElementDataDto.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/universal/data/dto/UniversalElementDataDto$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/universal/data/dto/UniversalElementDataDto;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<UniversalElementDataDto> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public UniversalElementDataDto() {
        this((String) null, (UniversalLayoutDataDto) null, (Map) null, 7, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void d(UniversalElementDataDto self, d output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc, 0) || self.tid != null) {
            output.z(serialDesc, 0, Y0.a, self.tid);
        }
        if (output.o(serialDesc, 1) || self.ld != null) {
            output.z(serialDesc, 1, UniversalLayoutDataDto.a.a, self.ld);
        }
        if (!output.o(serialDesc, 2) && self.cd == null) {
            return;
        }
        output.z(serialDesc, 2, j.b, self.cd);
    }

    public final Map<String, UniversalContentDataDto> a() {
        return this.cd;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final UniversalLayoutDataDto getLd() {
        return this.ld;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getTid() {
        return this.tid;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniversalElementDataDto)) {
            return false;
        }
        UniversalElementDataDto universalElementDataDto = (UniversalElementDataDto) other;
        return Intrinsics.e(this.tid, universalElementDataDto.tid) && Intrinsics.e(this.ld, universalElementDataDto.ld) && Intrinsics.e(this.cd, universalElementDataDto.cd);
    }

    public int hashCode() {
        String str = this.tid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        UniversalLayoutDataDto universalLayoutDataDto = this.ld;
        int iHashCode2 = (iHashCode + (universalLayoutDataDto == null ? 0 : universalLayoutDataDto.hashCode())) * 31;
        Map<String, UniversalContentDataDto> map = this.cd;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "UniversalElementDataDto(tid=" + this.tid + ", ld=" + this.ld + ", cd=" + this.cd + ")";
    }

    public /* synthetic */ UniversalElementDataDto(int i, String str, UniversalLayoutDataDto universalLayoutDataDto, Map map, T0 t0) {
        if ((i & 1) == 0) {
            this.tid = null;
        } else {
            this.tid = str;
        }
        if ((i & 2) == 0) {
            this.ld = null;
        } else {
            this.ld = universalLayoutDataDto;
        }
        if ((i & 4) == 0) {
            this.cd = null;
        } else {
            this.cd = map;
        }
    }

    public UniversalElementDataDto(String str, UniversalLayoutDataDto universalLayoutDataDto, Map<String, UniversalContentDataDto> map) {
        this.tid = str;
        this.ld = universalLayoutDataDto;
        this.cd = map;
    }

    public /* synthetic */ UniversalElementDataDto(String str, UniversalLayoutDataDto universalLayoutDataDto, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : universalLayoutDataDto, (i & 4) != 0 ? null : map);
    }
}
