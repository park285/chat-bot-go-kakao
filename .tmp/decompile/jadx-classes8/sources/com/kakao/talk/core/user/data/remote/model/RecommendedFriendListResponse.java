package com.kakao.talk.core.user.data.remote.model;

import My0.o;
import My0.p;
import Py0.c;
import Py0.d;
import Qy0.E0;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.X;
import Qy0.f;
import Qy0.i0;
import com.kakao.talk.core.user.data.remote.model.UserDto;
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

/* JADX INFO: compiled from: RecommendedFriendListResponse.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u0000 /2\u00020\u0001:\u0002 /BC\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b \u0010!\u0012\u0004\b#\u0010$\u001a\u0004\b\"\u0010\u001bR&\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b%\u0010&\u0012\u0004\b(\u0010$\u001a\u0004\b%\u0010'R \u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b)\u0010*\u0012\u0004\b,\u0010$\u001a\u0004\b)\u0010+R \u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010!\u0012\u0004\b.\u0010$\u001a\u0004\b-\u0010\u001b¨\u00060"}, d2 = {"Lcom/kakao/talk/core/user/data/remote/model/RecommendedFriendListResponse;", "", "", "seen0", "total", "", "Lcom/kakao/talk/core/user/data/remote/model/UserDto;", "friends", "", "recommendedAt", "status", "LQy0/T0;", "serializationConstructorMarker", "<init>", "(IILjava/util/List;JILQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "d", "(Lcom/kakao/talk/core/user/data/remote/model/RecommendedFriendListResponse;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getTotal", "getTotal$annotations", "()V", "b", "Ljava/util/List;", "()Ljava/util/List;", "getFriends$annotations", "c", "J", "()J", "getRecommendedAt$annotations", "getStatus", "getStatus$annotations", "Companion", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class RecommendedFriendListResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int e = 8;

    @JvmField
    public static final KSerializer<Object>[] f = {null, new f<>(UserDto.a.a), null, null};

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final int total;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final List<UserDto> friends;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final long recommendedAt;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final int status;

    /* JADX INFO: compiled from: RecommendedFriendListResponse.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/core/user/data/remote/model/RecommendedFriendListResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/core/user/data/remote/model/RecommendedFriendListResponse;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<RecommendedFriendListResponse> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: RecommendedFriendListResponse.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/core/user/data/remote/model/RecommendedFriendListResponse.$serializer", "LQy0/N;", "Lcom/kakao/talk/core/user/data/remote/model/RecommendedFriendListResponse;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/core/user/data/remote/model/RecommendedFriendListResponse;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/core/user/data/remote/model/RecommendedFriendListResponse;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<RecommendedFriendListResponse> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.core.user.data.remote.model.RecommendedFriendListResponse", aVar, 4);
            j0.p("total", false);
            j0.p("friends", false);
            j0.p("recommended_at", false);
            j0.p("status", false);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final RecommendedFriendListResponse deserialize(Decoder decoder) throws UnknownFieldException {
            int iE;
            int iE2;
            long j;
            int i;
            List list;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            My0.c[] cVarArr = RecommendedFriendListResponse.f;
            if (cVarB.i()) {
                iE = cVarB.e(serialDescriptor, 0);
                List list2 = (List) cVarB.s(serialDescriptor, 1, cVarArr[1], (Object) null);
                long jD = cVarB.d(serialDescriptor, 2);
                list = list2;
                iE2 = cVarB.e(serialDescriptor, 3);
                j = jD;
                i = 15;
            } else {
                long jD2 = 0;
                boolean z = true;
                iE = 0;
                int i2 = 0;
                List list3 = null;
                int iE3 = 0;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    if (iU == -1) {
                        z = false;
                    } else if (iU == 0) {
                        iE = cVarB.e(serialDescriptor, 0);
                        i2 |= 1;
                    } else if (iU == 1) {
                        list3 = (List) cVarB.s(serialDescriptor, 1, cVarArr[1], list3);
                        i2 |= 2;
                    } else if (iU == 2) {
                        jD2 = cVarB.d(serialDescriptor, 2);
                        i2 |= 4;
                    } else {
                        if (iU != 3) {
                            throw new UnknownFieldException(iU);
                        }
                        iE3 = cVarB.e(serialDescriptor, 3);
                        i2 |= 8;
                    }
                }
                iE2 = iE3;
                j = jD2;
                i = i2;
                list = list3;
            }
            int i3 = iE;
            cVarB.c(serialDescriptor);
            return new RecommendedFriendListResponse(i, i3, list, j, iE2, null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, RecommendedFriendListResponse value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            RecommendedFriendListResponse.d(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            KSerializer<?> kSerializer = RecommendedFriendListResponse.f[1];
            X x = X.a;
            return new KSerializer[]{x, kSerializer, i0.a, x};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public /* synthetic */ RecommendedFriendListResponse(int i, int i2, List list, long j, int i3, T0 t0) {
        if (15 != (i & 15)) {
            E0.b(i, 15, a.a.getDescriptor());
        }
        this.total = i2;
        this.friends = list;
        this.recommendedAt = j;
        this.status = i3;
    }

    @JvmStatic
    public static final /* synthetic */ void d(RecommendedFriendListResponse self, d output, SerialDescriptor serialDesc) {
        p[] pVarArr = f;
        output.l(serialDesc, 0, self.total);
        output.B(serialDesc, 1, pVarArr[1], self.friends);
        output.s(serialDesc, 2, self.recommendedAt);
        output.l(serialDesc, 3, self.status);
    }

    public final List<UserDto> b() {
        return this.friends;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getRecommendedAt() {
        return this.recommendedAt;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecommendedFriendListResponse)) {
            return false;
        }
        RecommendedFriendListResponse recommendedFriendListResponse = (RecommendedFriendListResponse) other;
        return this.total == recommendedFriendListResponse.total && Intrinsics.e(this.friends, recommendedFriendListResponse.friends) && this.recommendedAt == recommendedFriendListResponse.recommendedAt && this.status == recommendedFriendListResponse.status;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.total) * 31) + this.friends.hashCode()) * 31) + Long.hashCode(this.recommendedAt)) * 31) + Integer.hashCode(this.status);
    }

    public String toString() {
        return "RecommendedFriendListResponse(total=" + this.total + ", friends=" + this.friends + ", recommendedAt=" + this.recommendedAt + ", status=" + this.status + ")";
    }
}
