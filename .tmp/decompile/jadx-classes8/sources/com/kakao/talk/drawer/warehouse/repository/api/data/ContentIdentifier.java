package com.kakao.talk.drawer.warehouse.repository.api.data;

import My0.o;
import My0.p;
import Py0.c;
import Py0.d;
import Qy0.E0;
import Qy0.J;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.Y0;
import Qy0.f;
import Qy0.i;
import Qy0.i0;
import com.kakao.talk.chat.spoiler.Spoiler;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kw.k;

/* JADX INFO: compiled from: ContentIdentifier.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b$\b\u0087\b\u0018\u0000 =2\u00020\u0001:\u0002$=BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fBY\b\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u000e\u0010\u0014J'\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010\"\u001a\u00020\t2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b$\u0010%\u0012\u0004\b(\u0010)\u001a\u0004\b&\u0010'R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b*\u0010+\u0012\u0004\b,\u0010)\u001a\u0004\b*\u0010\u001eR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b&\u0010+\u0012\u0004\b.\u0010)\u001a\u0004\b-\u0010\u001eR\"\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001b\u0010/\u0012\u0004\b2\u0010)\u001a\u0004\b0\u00101R \u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b3\u00104\u0012\u0004\b7\u0010)\u001a\u0004\b5\u00106R(\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b8\u00109\u0012\u0004\b<\u0010)\u001a\u0004\b:\u0010;¨\u0006>"}, d2 = {"Lcom/kakao/talk/drawer/warehouse/repository/api/data/ContentIdentifier;", "", "", "logId", "", "bundleKey", "text", "Lkw/k;", "verticalType", "", "markdown", "", "Lcom/kakao/talk/chat/spoiler/Spoiler;", "spoilers", "<init>", "(JLjava/lang/String;Ljava/lang/String;Lkw/k;ZLjava/util/List;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(IJLjava/lang/String;Ljava/lang/String;Lkw/k;ZLjava/util/List;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "d", "(Lcom/kakao/talk/drawer/warehouse/repository/api/data/ContentIdentifier;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "c", "()J", "getLogId$annotations", "()V", "b", "Ljava/lang/String;", "getBundleKey$annotations", "getText", "getText$annotations", "Lkw/k;", "getVerticalType", "()Lkw/k;", "getVerticalType$annotations", "e", "Z", "getMarkdown", "()Z", "getMarkdown$annotations", "f", "Ljava/util/List;", "getSpoilers", "()Ljava/util/List;", "getSpoilers$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ContentIdentifier {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int g = 8;

    @JvmField
    public static final KSerializer<Object>[] h = {null, null, null, J.c("com.kakao.talk.drawer.warehouse.repository.api.data.VerticalType", k.values()), null, new f<>(Spoiler.a.a)};

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final long logId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String bundleKey;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final String text;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final k verticalType;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean markdown;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final List<Spoiler> spoilers;

    /* JADX INFO: compiled from: ContentIdentifier.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/drawer/warehouse/repository/api/data/ContentIdentifier$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/drawer/warehouse/repository/api/data/ContentIdentifier;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<ContentIdentifier> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: ContentIdentifier.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/drawer/warehouse/repository/api/data/ContentIdentifier.$serializer", "LQy0/N;", "Lcom/kakao/talk/drawer/warehouse/repository/api/data/ContentIdentifier;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/drawer/warehouse/repository/api/data/ContentIdentifier;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/drawer/warehouse/repository/api/data/ContentIdentifier;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<ContentIdentifier> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.drawer.warehouse.repository.api.data.ContentIdentifier", aVar, 6);
            j0.p("logId", false);
            j0.p("bundleKey", true);
            j0.p("text", true);
            j0.p("verticalType", true);
            j0.p("markdown", true);
            j0.p("spoilers", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ContentIdentifier deserialize(Decoder decoder) throws UnknownFieldException {
            boolean z;
            int i;
            String str;
            String str2;
            k kVar;
            List list;
            long j;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            My0.c[] cVarArr = ContentIdentifier.h;
            if (cVarB.i()) {
                long jD = cVarB.d(serialDescriptor, 0);
                Y0 y0 = Y0.a;
                String str3 = (String) cVarB.y(serialDescriptor, 1, y0, (Object) null);
                String str4 = (String) cVarB.y(serialDescriptor, 2, y0, (Object) null);
                k kVar2 = (k) cVarB.y(serialDescriptor, 3, cVarArr[3], (Object) null);
                boolean zC = cVarB.C(serialDescriptor, 4);
                list = (List) cVarB.y(serialDescriptor, 5, cVarArr[5], (Object) null);
                str2 = str4;
                z = zC;
                kVar = kVar2;
                i = 63;
                str = str3;
                j = jD;
            } else {
                boolean z2 = true;
                boolean zC2 = false;
                k kVar3 = null;
                List list2 = null;
                long jD2 = 0;
                int i2 = 0;
                String str5 = null;
                String str6 = null;
                while (z2) {
                    int iU = cVarB.u(serialDescriptor);
                    switch (iU) {
                        case -1:
                            z2 = false;
                            continue;
                        case 0:
                            jD2 = cVarB.d(serialDescriptor, 0);
                            i2 |= 1;
                            continue;
                        case 1:
                            str5 = (String) cVarB.y(serialDescriptor, 1, Y0.a, str5);
                            i2 |= 2;
                            break;
                        case 2:
                            str6 = (String) cVarB.y(serialDescriptor, 2, Y0.a, str6);
                            i2 |= 4;
                            break;
                        case 3:
                            kVar3 = (k) cVarB.y(serialDescriptor, 3, cVarArr[3], kVar3);
                            i2 |= 8;
                            break;
                        case 4:
                            zC2 = cVarB.C(serialDescriptor, 4);
                            i2 |= 16;
                            break;
                        case 5:
                            list2 = (List) cVarB.y(serialDescriptor, 5, cVarArr[5], list2);
                            i2 |= 32;
                            break;
                        default:
                            throw new UnknownFieldException(iU);
                    }
                }
                z = zC2;
                i = i2;
                str = str5;
                str2 = str6;
                kVar = kVar3;
                list = list2;
                j = jD2;
            }
            cVarB.c(serialDescriptor);
            return new ContentIdentifier(i, j, str, str2, kVar, z, list, (T0) null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, ContentIdentifier value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            ContentIdentifier.d(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            KSerializer[] kSerializerArr = ContentIdentifier.h;
            Y0 y0 = Y0.a;
            return new KSerializer[]{i0.a, Ny0.a.u(y0), Ny0.a.u(y0), Ny0.a.u(kSerializerArr[3]), i.a, Ny0.a.u(kSerializerArr[5])};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public /* synthetic */ ContentIdentifier(int i, long j, String str, String str2, k kVar, boolean z, List list, T0 t0) {
        if (1 != (i & 1)) {
            E0.b(i, 1, a.a.getDescriptor());
        }
        this.logId = j;
        if ((i & 2) == 0) {
            this.bundleKey = null;
        } else {
            this.bundleKey = str;
        }
        if ((i & 4) == 0) {
            this.text = null;
        } else {
            this.text = str2;
        }
        if ((i & 8) == 0) {
            this.verticalType = null;
        } else {
            this.verticalType = kVar;
        }
        if ((i & 16) == 0) {
            this.markdown = false;
        } else {
            this.markdown = z;
        }
        if ((i & 32) == 0) {
            this.spoilers = null;
        } else {
            this.spoilers = list;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void d(ContentIdentifier self, d output, SerialDescriptor serialDesc) {
        p[] pVarArr = h;
        output.s(serialDesc, 0, self.logId);
        if (output.o(serialDesc, 1) || self.bundleKey != null) {
            output.z(serialDesc, 1, Y0.a, self.bundleKey);
        }
        if (output.o(serialDesc, 2) || self.text != null) {
            output.z(serialDesc, 2, Y0.a, self.text);
        }
        if (output.o(serialDesc, 3) || self.verticalType != null) {
            output.z(serialDesc, 3, pVarArr[3], self.verticalType);
        }
        if (output.o(serialDesc, 4) || self.markdown) {
            output.m(serialDesc, 4, self.markdown);
        }
        if (!output.o(serialDesc, 5) && self.spoilers == null) {
            return;
        }
        output.z(serialDesc, 5, pVarArr[5], self.spoilers);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getBundleKey() {
        return this.bundleKey;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getLogId() {
        return this.logId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContentIdentifier)) {
            return false;
        }
        ContentIdentifier contentIdentifier = (ContentIdentifier) other;
        return this.logId == contentIdentifier.logId && Intrinsics.e(this.bundleKey, contentIdentifier.bundleKey) && Intrinsics.e(this.text, contentIdentifier.text) && this.verticalType == contentIdentifier.verticalType && this.markdown == contentIdentifier.markdown && Intrinsics.e(this.spoilers, contentIdentifier.spoilers);
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.logId) * 31;
        String str = this.bundleKey;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.text;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        k kVar = this.verticalType;
        int iHashCode4 = (((iHashCode3 + (kVar == null ? 0 : kVar.hashCode())) * 31) + Boolean.hashCode(this.markdown)) * 31;
        List<Spoiler> list = this.spoilers;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "ContentIdentifier(logId=" + this.logId + ", bundleKey=" + this.bundleKey + ", text=" + this.text + ", verticalType=" + this.verticalType + ", markdown=" + this.markdown + ", spoilers=" + this.spoilers + ")";
    }

    public ContentIdentifier(long j, String str, String str2, k kVar, boolean z, List<Spoiler> list) {
        this.logId = j;
        this.bundleKey = str;
        this.text = str2;
        this.verticalType = kVar;
        this.markdown = z;
        this.spoilers = list;
    }

    public /* synthetic */ ContentIdentifier(long j, String str, String str2, k kVar, boolean z, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : kVar, (i & 16) != 0 ? false : z, (i & 32) != 0 ? null : list);
    }
}
