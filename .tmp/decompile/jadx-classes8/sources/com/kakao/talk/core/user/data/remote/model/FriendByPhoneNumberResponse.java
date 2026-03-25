package com.kakao.talk.core.user.data.remote.model;

import My0.o;
import Py0.d;
import Qy0.T0;
import Qy0.Y0;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: FriendByPhoneNumberResponse.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0002\u001b\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B7\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0002\u0010\rJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u0012\u0004\b\u0019\u0010\u0003\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/kakao/talk/core/user/data/remote/model/FriendByPhoneNumberResponse;", "Lcom/kakao/talk/core/user/data/remote/model/FriendResponse;", "<init>", "()V", "", "seen0", "Lcom/kakao/talk/core/user/data/remote/model/UserDto;", "friend", "status", "", "pstnNumber", "LQy0/T0;", "serializationConstructorMarker", "(ILcom/kakao/talk/core/user/data/remote/model/UserDto;ILjava/lang/String;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "e", "(Lcom/kakao/talk/core/user/data/remote/model/FriendByPhoneNumberResponse;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "d", "Ljava/lang/String;", "()Ljava/lang/String;", "getPstnNumber$annotations", "Companion", "a", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FriendByPhoneNumberResponse extends FriendResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final String pstnNumber;

    /* JADX INFO: compiled from: FriendByPhoneNumberResponse.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/core/user/data/remote/model/FriendByPhoneNumberResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/core/user/data/remote/model/FriendByPhoneNumberResponse;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<FriendByPhoneNumberResponse> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ FriendByPhoneNumberResponse(int i, UserDto userDto, int i2, String str, T0 t0) {
        super(i, userDto, i2, t0);
        if ((i & 4) == 0) {
            this.pstnNumber = null;
        } else {
            this.pstnNumber = str;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void e(FriendByPhoneNumberResponse self, d output, SerialDescriptor serialDesc) {
        FriendResponse.c(self, output, serialDesc);
        if (!output.o(serialDesc, 2) && self.pstnNumber == null) {
            return;
        }
        output.z(serialDesc, 2, Y0.a, self.pstnNumber);
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getPstnNumber() {
        return this.pstnNumber;
    }

    public FriendByPhoneNumberResponse() {
    }
}
