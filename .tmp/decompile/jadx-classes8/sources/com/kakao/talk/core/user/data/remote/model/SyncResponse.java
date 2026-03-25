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
import Qy0.Y0;
import Qy0.c0;
import Qy0.f;
import Qy0.i0;
import com.kakao.talk.core.user.data.remote.model.UserDto;
import iq.EnumC2825b;
import java.util.List;
import java.util.Map;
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

/* JADX INFO: compiled from: SyncResponse.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0087\b\u0018\u0000 ?2\u00020\u0001:\u0002%?B\u0083\u0001\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b%\u0010&\u0012\u0004\b(\u0010)\u001a\u0004\b'\u0010 R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b*\u0010+\u0012\u0004\b-\u0010)\u001a\u0004\b,\u0010\u001eR \u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b.\u0010/\u0012\u0004\b2\u0010)\u001a\u0004\b0\u00101R \u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b3\u0010&\u0012\u0004\b5\u0010)\u001a\u0004\b4\u0010 R&\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b6\u00107\u0012\u0004\b9\u0010)\u001a\u0004\b.\u00108R&\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b0\u00107\u0012\u0004\b:\u0010)\u001a\u0004\b*\u00108R&\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b4\u00107\u0012\u0004\b;\u0010)\u001a\u0004\b6\u00108R,\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u000f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001b\u0010<\u0012\u0004\b>\u0010)\u001a\u0004\b3\u0010=¨\u0006@"}, d2 = {"Lcom/kakao/talk/core/user/data/remote/model/SyncResponse;", "", "", "seen0", "status", "", "message", "", "syncTime", "total", "", "Lcom/kakao/talk/core/user/data/remote/model/UserDto;", "friends", "channels", "purgedFriends", "", "newBadges", "LQy0/T0;", "serializationConstructorMarker", "<init>", "(IILjava/lang/String;JILjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/Map;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "h", "(Lcom/kakao/talk/core/user/data/remote/model/SyncResponse;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getStatus", "getStatus$annotations", "()V", "b", "Ljava/lang/String;", "getMessage", "getMessage$annotations", "c", "J", "f", "()J", "getSyncTime$annotations", "d", "g", "getTotal$annotations", "e", "Ljava/util/List;", "()Ljava/util/List;", "getFriends$annotations", "getChannels$annotations", "getPurgedFriends$annotations", "Ljava/util/Map;", "()Ljava/util/Map;", "getNewBadges$annotations", "Companion", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class SyncResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int i = 8;

    @JvmField
    public static final KSerializer<Object>[] j;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final int status;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String message;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final long syncTime;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final int total;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final List<UserDto> friends;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final List<UserDto> channels;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final List<UserDto> purgedFriends;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public final Map<Integer, Long> newBadges;

    /* JADX INFO: compiled from: SyncResponse.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/core/user/data/remote/model/SyncResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/core/user/data/remote/model/SyncResponse;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<SyncResponse> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: SyncResponse.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/core/user/data/remote/model/SyncResponse.$serializer", "LQy0/N;", "Lcom/kakao/talk/core/user/data/remote/model/SyncResponse;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/core/user/data/remote/model/SyncResponse;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/core/user/data/remote/model/SyncResponse;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<SyncResponse> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.core.user.data.remote.model.SyncResponse", aVar, 8);
            j0.p("status", false);
            j0.p("message", true);
            j0.p("syncTime", false);
            j0.p("total", false);
            j0.p("friends", false);
            j0.p("channels", false);
            j0.p("purgedFriends", false);
            j0.p("newBadges", false);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final SyncResponse deserialize(Decoder decoder) throws UnknownFieldException {
            int iE;
            Map map;
            List list;
            List list2;
            int i;
            int i2;
            String str;
            List list3;
            long j;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            My0.c[] cVarArr = SyncResponse.j;
            int i3 = 7;
            if (cVarB.i()) {
                iE = cVarB.e(serialDescriptor, 0);
                String str2 = (String) cVarB.y(serialDescriptor, 1, Y0.a, (Object) null);
                long jD = cVarB.d(serialDescriptor, 2);
                int iE2 = cVarB.e(serialDescriptor, 3);
                List list4 = (List) cVarB.s(serialDescriptor, 4, cVarArr[4], (Object) null);
                List list5 = (List) cVarB.s(serialDescriptor, 5, cVarArr[5], (Object) null);
                List list6 = (List) cVarB.s(serialDescriptor, 6, cVarArr[6], (Object) null);
                map = (Map) cVarB.s(serialDescriptor, 7, cVarArr[7], (Object) null);
                i = iE2;
                list3 = list4;
                i2 = 255;
                list = list6;
                list2 = list5;
                str = str2;
                j = jD;
            } else {
                boolean z = true;
                iE = 0;
                Map map2 = null;
                List list7 = null;
                List list8 = null;
                long jD2 = 0;
                int iE3 = 0;
                int i4 = 0;
                List list9 = null;
                String str3 = null;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    switch (iU) {
                        case -1:
                            z = false;
                            break;
                        case 0:
                            iE = cVarB.e(serialDescriptor, 0);
                            i4 |= 1;
                            i3 = 7;
                            break;
                        case 1:
                            str3 = (String) cVarB.y(serialDescriptor, 1, Y0.a, str3);
                            i4 |= 2;
                            i3 = 7;
                            break;
                        case 2:
                            jD2 = cVarB.d(serialDescriptor, 2);
                            i4 |= 4;
                            break;
                        case 3:
                            iE3 = cVarB.e(serialDescriptor, 3);
                            i4 |= 8;
                            break;
                        case 4:
                            list8 = (List) cVarB.s(serialDescriptor, 4, cVarArr[4], list8);
                            i4 |= 16;
                            break;
                        case 5:
                            list9 = (List) cVarB.s(serialDescriptor, 5, cVarArr[5], list9);
                            i4 |= 32;
                            break;
                        case 6:
                            list7 = (List) cVarB.s(serialDescriptor, 6, cVarArr[6], list7);
                            i4 |= 64;
                            break;
                        case 7:
                            map2 = (Map) cVarB.s(serialDescriptor, i3, cVarArr[i3], map2);
                            i4 |= EnumC2825b.GCM_TAG_BITS_LENGTH;
                            break;
                        default:
                            throw new UnknownFieldException(iU);
                    }
                }
                map = map2;
                list = list7;
                list2 = list9;
                i = iE3;
                i2 = i4;
                str = str3;
                list3 = list8;
                j = jD2;
            }
            int i5 = iE;
            cVarB.c(serialDescriptor);
            return new SyncResponse(i2, i5, str, j, i, list3, list2, list, map, null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, SyncResponse value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            SyncResponse.h(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            KSerializer<?>[] kSerializerArr = SyncResponse.j;
            KSerializer<?> kSerializerU = Ny0.a.u(Y0.a);
            KSerializer<?> kSerializer = kSerializerArr[4];
            KSerializer<?> kSerializer2 = kSerializerArr[5];
            KSerializer<?> kSerializer3 = kSerializerArr[6];
            KSerializer<?> kSerializer4 = kSerializerArr[7];
            X x = X.a;
            return new KSerializer[]{x, kSerializerU, i0.a, x, kSerializer, kSerializer2, kSerializer3, kSerializer4};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    static {
        UserDto.a aVar = UserDto.a.a;
        j = new KSerializer[]{null, null, null, null, new f<>(aVar), new f<>(aVar), new f<>(aVar), new c0<>(X.a, i0.a)};
    }

    public /* synthetic */ SyncResponse(int i2, int i3, String str, long j2, int i4, List list, List list2, List list3, Map map, T0 t0) {
        if (253 != (i2 & 253)) {
            E0.b(i2, 253, a.a.getDescriptor());
        }
        this.status = i3;
        if ((i2 & 2) == 0) {
            this.message = null;
        } else {
            this.message = str;
        }
        this.syncTime = j2;
        this.total = i4;
        this.friends = list;
        this.channels = list2;
        this.purgedFriends = list3;
        this.newBadges = map;
    }

    @JvmStatic
    public static final /* synthetic */ void h(SyncResponse self, d output, SerialDescriptor serialDesc) {
        p[] pVarArr = j;
        output.l(serialDesc, 0, self.status);
        if (output.o(serialDesc, 1) || self.message != null) {
            output.z(serialDesc, 1, Y0.a, self.message);
        }
        output.s(serialDesc, 2, self.syncTime);
        output.l(serialDesc, 3, self.total);
        output.B(serialDesc, 4, pVarArr[4], self.friends);
        output.B(serialDesc, 5, pVarArr[5], self.channels);
        output.B(serialDesc, 6, pVarArr[6], self.purgedFriends);
        output.B(serialDesc, 7, pVarArr[7], self.newBadges);
    }

    public final List<UserDto> b() {
        return this.channels;
    }

    public final List<UserDto> c() {
        return this.friends;
    }

    public final Map<Integer, Long> d() {
        return this.newBadges;
    }

    public final List<UserDto> e() {
        return this.purgedFriends;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SyncResponse)) {
            return false;
        }
        SyncResponse syncResponse = (SyncResponse) other;
        return this.status == syncResponse.status && Intrinsics.e(this.message, syncResponse.message) && this.syncTime == syncResponse.syncTime && this.total == syncResponse.total && Intrinsics.e(this.friends, syncResponse.friends) && Intrinsics.e(this.channels, syncResponse.channels) && Intrinsics.e(this.purgedFriends, syncResponse.purgedFriends) && Intrinsics.e(this.newBadges, syncResponse.newBadges);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final long getSyncTime() {
        return this.syncTime;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getTotal() {
        return this.total;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.status) * 31;
        String str = this.message;
        return ((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Long.hashCode(this.syncTime)) * 31) + Integer.hashCode(this.total)) * 31) + this.friends.hashCode()) * 31) + this.channels.hashCode()) * 31) + this.purgedFriends.hashCode()) * 31) + this.newBadges.hashCode();
    }

    public String toString() {
        return "SyncResponse(status=" + this.status + ", message=" + this.message + ", syncTime=" + this.syncTime + ", total=" + this.total + ", friends=" + this.friends + ", channels=" + this.channels + ", purgedFriends=" + this.purgedFriends + ", newBadges=" + this.newBadges + ")";
    }
}
