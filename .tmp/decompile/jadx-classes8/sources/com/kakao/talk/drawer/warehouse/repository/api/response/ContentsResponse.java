package com.kakao.talk.drawer.warehouse.repository.api.response;

import My0.o;
import Py0.c;
import Py0.d;
import Qy0.E0;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.f;
import Qy0.i;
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

/* JADX INFO: compiled from: ContentsResponse.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0087\b\u0018\u0000 (*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0002\u001f(B3\b\u0010\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJG\u0010\u0015\u001a\u00020\u0014\"\n\b\u0001\u0010\u0001*\u0004\u0018\u00010\u00022\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001d\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR \u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001f\u0010 \u0012\u0004\b\"\u0010#\u001a\u0004\b\u001f\u0010!R&\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b$\u0010%\u0012\u0004\b'\u0010#\u001a\u0004\b$\u0010&¨\u0006)"}, d2 = {"Lcom/kakao/talk/drawer/warehouse/repository/api/response/ContentsResponse;", "T", "", "", "seen0", "", "hasMore", "", "items", "LQy0/T0;", "serializationConstructorMarker", "<init>", "(IZLjava/util/List;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "Lkotlinx/serialization/KSerializer;", "typeSerial0", "", "c", "(Lcom/kakao/talk/drawer/warehouse/repository/api/response/ContentsResponse;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;Lkotlinx/serialization/KSerializer;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "()Z", "getHasMore$annotations", "()V", "b", "Ljava/util/List;", "()Ljava/util/List;", "getItems$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ContentsResponse<T> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int c = 8;

    @JvmField
    public static final SerialDescriptor d;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean hasMore;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final List<T> items;

    /* JADX INFO: compiled from: ContentsResponse.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00070\u00060\u0005\"\u0004\b\u0001\u0010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00070\u0005¨\u0006\t"}, d2 = {"Lcom/kakao/talk/drawer/warehouse/repository/api/response/ContentsResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/drawer/warehouse/repository/api/response/ContentsResponse;", "T", "typeSerial0", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final <T> KSerializer<ContentsResponse<T>> serializer(KSerializer<T> typeSerial0) {
            Intrinsics.j(typeSerial0, "typeSerial0");
            return new a(typeSerial0);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: ContentsResponse.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000*\u0004\b\u0001\u0010\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00030\u0002B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0017\b\u0016\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bJ#\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00010\u00032\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0013¢\u0006\u0004\b\u0016\u0010\u0015R\u0017\u0010\u0018\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"com/kakao/talk/drawer/warehouse/repository/api/response/ContentsResponse.$serializer", "T", "LQy0/N;", "Lcom/kakao/talk/drawer/warehouse/repository/api/response/ContentsResponse;", "<init>", "()V", "Lkotlinx/serialization/KSerializer;", "typeSerial0", "(Lkotlinx/serialization/KSerializer;)V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/drawer/warehouse/repository/api/response/ContentsResponse;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/drawer/warehouse/repository/api/response/ContentsResponse;", "", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "typeParametersSerializers", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a<T> implements N<ContentsResponse<T>> {
        public final /* synthetic */ KSerializer<?> a;
        private final SerialDescriptor descriptor;

        public a() {
            J0 j0 = new J0("com.kakao.talk.drawer.warehouse.repository.api.response.ContentsResponse", this, 2);
            j0.p("hasMore", false);
            j0.p("items", false);
            this.descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ContentsResponse<T> deserialize(Decoder decoder) throws UnknownFieldException {
            List list;
            boolean zC;
            int i;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = this.descriptor;
            c cVarB = decoder.b(serialDescriptor);
            T0 t0 = null;
            if (cVarB.i()) {
                zC = cVarB.C(serialDescriptor, 0);
                list = (List) cVarB.s(serialDescriptor, 1, new f(this.a), (Object) null);
                i = 3;
            } else {
                boolean z = true;
                boolean zC2 = false;
                int i2 = 0;
                List list2 = null;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    if (iU == -1) {
                        z = false;
                    } else if (iU == 0) {
                        zC2 = cVarB.C(serialDescriptor, 0);
                        i2 |= 1;
                    } else {
                        if (iU != 1) {
                            throw new UnknownFieldException(iU);
                        }
                        list2 = (List) cVarB.s(serialDescriptor, 1, new f(this.a), list2);
                        i2 |= 2;
                    }
                }
                list = list2;
                zC = zC2;
                i = i2;
            }
            cVarB.c(serialDescriptor);
            return new ContentsResponse<>(i, zC, list, t0);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, ContentsResponse<T> value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = this.descriptor;
            d dVarB = encoder.b(serialDescriptor);
            ContentsResponse.c(value, dVarB, serialDescriptor, this.a);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            return new KSerializer[]{i.a, new f<>(this.a)};
        }

        public final SerialDescriptor getDescriptor() {
            return this.descriptor;
        }

        public final KSerializer<?>[] typeParametersSerializers() {
            return new KSerializer[]{this.a};
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(KSerializer<T> kSerializer) {
            this();
            Intrinsics.j(kSerializer, "typeSerial0");
            this.a = kSerializer;
        }
    }

    static {
        J0 j0 = new J0("com.kakao.talk.drawer.warehouse.repository.api.response.ContentsResponse", (N) null, 2);
        j0.p("hasMore", false);
        j0.p("items", false);
        d = j0;
    }

    public /* synthetic */ ContentsResponse(int i, boolean z, List list, T0 t0) {
        if (3 != (i & 3)) {
            E0.b(i, 3, d);
        }
        this.hasMore = z;
        this.items = list;
    }

    @JvmStatic
    public static final /* synthetic */ void c(ContentsResponse self, d output, SerialDescriptor serialDesc, KSerializer typeSerial0) {
        output.m(serialDesc, 0, self.hasMore);
        output.B(serialDesc, 1, new f(typeSerial0), self.items);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final List<T> b() {
        return this.items;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContentsResponse)) {
            return false;
        }
        ContentsResponse contentsResponse = (ContentsResponse) other;
        return this.hasMore == contentsResponse.hasMore && Intrinsics.e(this.items, contentsResponse.items);
    }

    public int hashCode() {
        return (Boolean.hashCode(this.hasMore) * 31) + this.items.hashCode();
    }

    public String toString() {
        return "ContentsResponse(hasMore=" + this.hasMore + ", items=" + this.items + ")";
    }
}
