package com.kakao.talk.bubble.scrap;

import My0.o;
import Py0.d;
import Qy0.T0;
import Qy0.Y0;
import com.kakao.talk.bubble.universal.data.dto.UniversalContentDataDto;
import com.kakao.talk.bubble.universal.data.dto.UniversalLayoutDataDto;
import com.kakao.talk.bubble.universal.validator.UniversalPublicData;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import xn.j;

/* JADX INFO: compiled from: UniversalScrapElementData.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u0000 22\u00020\u0001:\u0002\"2BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fBO\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u000b\u0010\u0011J'\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\"\u0010#\u0012\u0004\b%\u0010&\u001a\u0004\b$\u0010\u001bR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b'\u0010(\u0012\u0004\b+\u0010&\u001a\u0004\b)\u0010*R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b)\u0010,\u0012\u0004\b.\u0010&\u001a\u0004\b'\u0010-R.\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b$\u0010/\u0012\u0004\b1\u0010&\u001a\u0004\b\"\u00100¨\u00063"}, d2 = {"Lcom/kakao/talk/bubble/scrap/UniversalScrapElementData;", "", "", "tid", "Lcom/kakao/talk/bubble/universal/validator/UniversalPublicData;", "pd", "Lcom/kakao/talk/bubble/universal/data/dto/UniversalLayoutDataDto;", "ld", "", "Lcom/kakao/talk/bubble/universal/data/dto/UniversalContentDataDto;", "cd", "<init>", "(Ljava/lang/String;Lcom/kakao/talk/bubble/universal/validator/UniversalPublicData;Lcom/kakao/talk/bubble/universal/data/dto/UniversalLayoutDataDto;Ljava/util/Map;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/String;Lcom/kakao/talk/bubble/universal/validator/UniversalPublicData;Lcom/kakao/talk/bubble/universal/data/dto/UniversalLayoutDataDto;Ljava/util/Map;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "e", "(Lcom/kakao/talk/bubble/scrap/UniversalScrapElementData;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "d", "getTid$annotations", "()V", "b", "Lcom/kakao/talk/bubble/universal/validator/UniversalPublicData;", "c", "()Lcom/kakao/talk/bubble/universal/validator/UniversalPublicData;", "getPd$annotations", "Lcom/kakao/talk/bubble/universal/data/dto/UniversalLayoutDataDto;", "()Lcom/kakao/talk/bubble/universal/data/dto/UniversalLayoutDataDto;", "getLd$annotations", "Ljava/util/Map;", "()Ljava/util/Map;", "getCd$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UniversalScrapElementData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int e = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String tid;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final UniversalPublicData pd;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final UniversalLayoutDataDto ld;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final Map<String, UniversalContentDataDto> cd;

    /* JADX INFO: compiled from: UniversalScrapElementData.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/scrap/UniversalScrapElementData$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/scrap/UniversalScrapElementData;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<UniversalScrapElementData> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public UniversalScrapElementData() {
        this((String) null, (UniversalPublicData) null, (UniversalLayoutDataDto) null, (Map) null, 15, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void e(UniversalScrapElementData self, d output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc, 0) || self.tid != null) {
            output.z(serialDesc, 0, Y0.a, self.tid);
        }
        if (output.o(serialDesc, 1) || self.pd != null) {
            output.z(serialDesc, 1, UniversalPublicData.a.a, self.pd);
        }
        if (output.o(serialDesc, 2) || self.ld != null) {
            output.z(serialDesc, 2, UniversalLayoutDataDto.a.a, self.ld);
        }
        if (!output.o(serialDesc, 3) && self.cd == null) {
            return;
        }
        output.z(serialDesc, 3, j.b, self.cd);
    }

    public final Map<String, UniversalContentDataDto> a() {
        return this.cd;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final UniversalLayoutDataDto getLd() {
        return this.ld;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final UniversalPublicData getPd() {
        return this.pd;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getTid() {
        return this.tid;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniversalScrapElementData)) {
            return false;
        }
        UniversalScrapElementData universalScrapElementData = (UniversalScrapElementData) other;
        return Intrinsics.e(this.tid, universalScrapElementData.tid) && Intrinsics.e(this.pd, universalScrapElementData.pd) && Intrinsics.e(this.ld, universalScrapElementData.ld) && Intrinsics.e(this.cd, universalScrapElementData.cd);
    }

    public int hashCode() {
        String str = this.tid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        UniversalPublicData universalPublicData = this.pd;
        int iHashCode2 = (iHashCode + (universalPublicData == null ? 0 : universalPublicData.hashCode())) * 31;
        UniversalLayoutDataDto universalLayoutDataDto = this.ld;
        int iHashCode3 = (iHashCode2 + (universalLayoutDataDto == null ? 0 : universalLayoutDataDto.hashCode())) * 31;
        Map<String, UniversalContentDataDto> map = this.cd;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "UniversalScrapElementData(tid=" + this.tid + ", pd=" + this.pd + ", ld=" + this.ld + ", cd=" + this.cd + ")";
    }

    public /* synthetic */ UniversalScrapElementData(int i, String str, UniversalPublicData universalPublicData, UniversalLayoutDataDto universalLayoutDataDto, Map map, T0 t0) {
        if ((i & 1) == 0) {
            this.tid = null;
        } else {
            this.tid = str;
        }
        if ((i & 2) == 0) {
            this.pd = null;
        } else {
            this.pd = universalPublicData;
        }
        if ((i & 4) == 0) {
            this.ld = null;
        } else {
            this.ld = universalLayoutDataDto;
        }
        if ((i & 8) == 0) {
            this.cd = null;
        } else {
            this.cd = map;
        }
    }

    public UniversalScrapElementData(String str, UniversalPublicData universalPublicData, UniversalLayoutDataDto universalLayoutDataDto, Map<String, UniversalContentDataDto> map) {
        this.tid = str;
        this.pd = universalPublicData;
        this.ld = universalLayoutDataDto;
        this.cd = map;
    }

    public /* synthetic */ UniversalScrapElementData(String str, UniversalPublicData universalPublicData, UniversalLayoutDataDto universalLayoutDataDto, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : universalPublicData, (i & 4) != 0 ? null : universalLayoutDataDto, (i & 8) != 0 ? null : map);
    }
}
