package com.kakao.talk.core.user.data.remote.model;

import My0.o;
import Py0.d;
import Qy0.T0;
import com.kakao.talk.core.user.data.remote.model.UserDto;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: FriendResponse.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0017\u0018\u0000 \u001e2\u00020\u0001:\u0002\u0014\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B-\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0002\u0010\u000bJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u0012\u0004\b\u0017\u0010\u0003\u001a\u0004\b\u0014\u0010\u0016R(\u0010\b\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u0018\u0010\u0019\u0012\u0004\b\u001d\u0010\u0003\u001a\u0004\b\u0018\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, d2 = {"Lcom/kakao/talk/core/user/data/remote/model/FriendResponse;", "", "<init>", "()V", "", "seen0", "Lcom/kakao/talk/core/user/data/remote/model/UserDto;", "friend", "status", "LQy0/T0;", "serializationConstructorMarker", "(ILcom/kakao/talk/core/user/data/remote/model/UserDto;ILQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "c", "(Lcom/kakao/talk/core/user/data/remote/model/FriendResponse;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "a", "Lcom/kakao/talk/core/user/data/remote/model/UserDto;", "()Lcom/kakao/talk/core/user/data/remote/model/UserDto;", "getFriend$annotations", "b", "I", "()I", "setStatus", "(I)V", "getStatus$annotations", "Companion", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class FriendResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int c = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final UserDto friend;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int status;

    /* JADX INFO: compiled from: FriendResponse.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/core/user/data/remote/model/FriendResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/core/user/data/remote/model/FriendResponse;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<FriendResponse> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public FriendResponse() {
        this.status = Hq.a.UNDEFINED.getValue();
    }

    @JvmStatic
    public static final /* synthetic */ void c(FriendResponse self, d output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc, 0) || self.friend != null) {
            output.z(serialDesc, 0, UserDto.a.a, self.friend);
        }
        if (!output.o(serialDesc, 1) && self.status == Hq.a.UNDEFINED.getValue()) {
            return;
        }
        output.l(serialDesc, 1, self.status);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final UserDto getFriend() {
        return this.friend;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    public /* synthetic */ FriendResponse(int i, UserDto userDto, int i2, T0 t0) {
        this.friend = (i & 1) == 0 ? null : userDto;
        if ((i & 2) == 0) {
            this.status = Hq.a.UNDEFINED.getValue();
        } else {
            this.status = i2;
        }
    }
}
