package com.kakao.talk.core.user.data.remote.model;

import My0.o;
import My0.p;
import Py0.d;
import Qy0.T0;
import Qy0.Y0;
import Qy0.c0;
import Qy0.f;
import Qy0.i0;
import com.kakao.talk.core.user.data.remote.model.UserDto;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.w;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: FriendUpdateResponse.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b$\b\u0007\u0018\u0000 =2\u00020\u0001:\u0002\u001f=B\u0007¢\u0006\u0004\b\u0002\u0010\u0003Bk\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r\u0018\u00010\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0004\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0002\u0010\u0014J'\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001d\u0010\u001eR(\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001f\u0010 \u0012\u0004\b%\u0010\u0003\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R*\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b&\u0010'\u0012\u0004\b+\u0010\u0003\u001a\u0004\b(\u0010\u001e\"\u0004\b)\u0010*R \u0010\t\u001a\u00020\u00048\u0006X\u0087D¢\u0006\u0012\n\u0004\b,\u0010 \u0012\u0004\b.\u0010\u0003\u001a\u0004\b-\u0010\"R(\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8FX\u0087\u0004¢\u0006\u0012\n\u0004\b\u001b\u0010/\u0012\u0004\b1\u0010\u0003\u001a\u0004\b&\u00100R \u0010\u000e\u001a\u00020\r8\u0006X\u0087D¢\u0006\u0012\n\u0004\b2\u00103\u0012\u0004\b6\u0010\u0003\u001a\u0004\b4\u00105R.\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\r\u0018\u00010\u000f8FX\u0087\u0004¢\u0006\u0012\n\u0004\b7\u00108\u0012\u0004\b:\u0010\u0003\u001a\u0004\b,\u00109R\u001a\u0010\u0011\u001a\u00020\u00048\u0002X\u0083D¢\u0006\f\n\u0004\b;\u0010 \u0012\u0004\b<\u0010\u0003¨\u0006>"}, d2 = {"Lcom/kakao/talk/core/user/data/remote/model/FriendUpdateResponse;", "", "<init>", "()V", "", "seen0", "status", "", "message", "total", "", "Lcom/kakao/talk/core/user/data/remote/model/UserDto;", "friends", "", "token", "", "newBadges", "phoneNumberType", "LQy0/T0;", "serializationConstructorMarker", "(IILjava/lang/String;ILjava/util/List;JLjava/util/Map;ILQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "d", "(Lcom/kakao/talk/core/user/data/remote/model/FriendUpdateResponse;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "a", "I", "getStatus", "()I", "setStatus", "(I)V", "getStatus$annotations", "b", "Ljava/lang/String;", "getMessage", "setMessage", "(Ljava/lang/String;)V", "getMessage$annotations", "c", "getTotal", "getTotal$annotations", "Ljava/util/List;", "()Ljava/util/List;", "getFriends$annotations", "e", "J", "getToken", "()J", "getToken$annotations", "f", "Ljava/util/Map;", "()Ljava/util/Map;", "getNewBadges$annotations", "g", "getPhoneNumberType$annotations", "Companion", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FriendUpdateResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int h = 8;

    @JvmField
    public static final KSerializer<Object>[] i = {null, null, null, new f<>(UserDto.a.a), null, new c0<>(Y0.a, i0.a), null};

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public int status;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public String message;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final int total;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final List<UserDto> friends;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final long token;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Map<String, Long> newBadges;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final int phoneNumberType;

    /* JADX INFO: compiled from: FriendUpdateResponse.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/core/user/data/remote/model/FriendUpdateResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/core/user/data/remote/model/FriendUpdateResponse;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<FriendUpdateResponse> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public FriendUpdateResponse() {
    }

    @JvmStatic
    public static final /* synthetic */ void d(FriendUpdateResponse self, d output, SerialDescriptor serialDesc) {
        p[] pVarArr = i;
        if (output.o(serialDesc, 0) || self.status != 0) {
            output.l(serialDesc, 0, self.status);
        }
        if (output.o(serialDesc, 1) || self.message != null) {
            output.z(serialDesc, 1, Y0.a, self.message);
        }
        if (output.o(serialDesc, 2) || self.total != 0) {
            output.l(serialDesc, 2, self.total);
        }
        if (output.o(serialDesc, 3) || self.b() != null) {
            output.z(serialDesc, 3, pVarArr[3], self.b());
        }
        if (output.o(serialDesc, 4) || self.token != 0) {
            output.s(serialDesc, 4, self.token);
        }
        if (output.o(serialDesc, 5) || self.c() != null) {
            output.z(serialDesc, 5, pVarArr[5], self.c());
        }
        if (!output.o(serialDesc, 6) && self.phoneNumberType == 0) {
            return;
        }
        output.l(serialDesc, 6, self.phoneNumberType);
    }

    public final List<UserDto> b() {
        List<UserDto> list = this.friends;
        return list == null ? CollectionsKt.emptyList() : list;
    }

    public final Map<String, Long> c() {
        Map<String, Long> map = this.newBadges;
        return map == null ? w.j() : map;
    }

    public String toString() {
        return "FriendUpdateResponse {total : " + this.total + ", friends : " + b() + ", token : " + this.token + ", newBadges : " + c() + ", phoneNumberType : " + this.phoneNumberType + "}";
    }

    public /* synthetic */ FriendUpdateResponse(int i2, int i3, String str, int i4, List list, long j, Map map, int i5, T0 t0) {
        if ((i2 & 1) == 0) {
            this.status = 0;
        } else {
            this.status = i3;
        }
        if ((i2 & 2) == 0) {
            this.message = null;
        } else {
            this.message = str;
        }
        if ((i2 & 4) == 0) {
            this.total = 0;
        } else {
            this.total = i4;
        }
        if ((i2 & 8) == 0) {
            this.friends = null;
        } else {
            this.friends = list;
        }
        if ((i2 & 16) == 0) {
            this.token = 0L;
        } else {
            this.token = j;
        }
        if ((i2 & 32) == 0) {
            this.newBadges = null;
        } else {
            this.newBadges = map;
        }
        if ((i2 & 64) == 0) {
            this.phoneNumberType = 0;
        } else {
            this.phoneNumberType = i5;
        }
    }
}
