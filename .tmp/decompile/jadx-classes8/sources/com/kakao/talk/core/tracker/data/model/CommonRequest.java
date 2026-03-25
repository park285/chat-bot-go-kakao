package com.kakao.talk.core.tracker.data.model;

import My0.o;
import Py0.c;
import Py0.d;
import Qy0.E0;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.Y0;
import com.kakao.talk.core.tracker.data.model.CommonPropsRequest;
import com.kakao.talk.core.tracker.data.model.UserRequest;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: CommonRequest.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0081\b\u0018\u0000 52\u00020\u0001:\u0002\u00175B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bBM\b\u0010\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u0010J'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0017\u0010!\u0012\u0004\b#\u0010$\u001a\u0004\b\"\u0010\u001aR \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b%\u0010!\u0012\u0004\b'\u0010$\u001a\u0004\b&\u0010\u001aR \u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b(\u0010!\u0012\u0004\b*\u0010$\u001a\u0004\b)\u0010\u001aR \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b+\u0010,\u0012\u0004\b/\u0010$\u001a\u0004\b-\u0010.R \u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b0\u00101\u0012\u0004\b4\u0010$\u001a\u0004\b2\u00103¨\u00066"}, d2 = {"Lcom/kakao/talk/core/tracker/data/model/CommonRequest;", "", "", "service", "action", "from", "Lcom/kakao/talk/core/tracker/data/model/CommonPropsRequest;", "props", "Lcom/kakao/talk/core/tracker/data/model/UserRequest;", "user", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/kakao/talk/core/tracker/data/model/CommonPropsRequest;Lcom/kakao/talk/core/tracker/data/model/UserRequest;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/kakao/talk/core/tracker/data/model/CommonPropsRequest;Lcom/kakao/talk/core/tracker/data/model/UserRequest;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "a", "(Lcom/kakao/talk/core/tracker/data/model/CommonRequest;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getService", "getService$annotations", "()V", "b", "getAction", "getAction$annotations", "c", "getFrom", "getFrom$annotations", "d", "Lcom/kakao/talk/core/tracker/data/model/CommonPropsRequest;", "getProps", "()Lcom/kakao/talk/core/tracker/data/model/CommonPropsRequest;", "getProps$annotations", "e", "Lcom/kakao/talk/core/tracker/data/model/UserRequest;", "getUser", "()Lcom/kakao/talk/core/tracker/data/model/UserRequest;", "getUser$annotations", "Companion", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CommonRequest {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String service;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String action;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final String from;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final CommonPropsRequest props;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final UserRequest user;

    /* JADX INFO: compiled from: CommonRequest.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/core/tracker/data/model/CommonRequest$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/core/tracker/data/model/CommonRequest;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<CommonRequest> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: CommonRequest.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/core/tracker/data/model/CommonRequest.$serializer", "LQy0/N;", "Lcom/kakao/talk/core/tracker/data/model/CommonRequest;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/core/tracker/data/model/CommonRequest;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/core/tracker/data/model/CommonRequest;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<CommonRequest> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.core.tracker.data.model.CommonRequest", aVar, 5);
            j0.p("service", false);
            j0.p("action", false);
            j0.p("from", false);
            j0.p("props", false);
            j0.p("user", false);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final CommonRequest deserialize(Decoder decoder) throws UnknownFieldException {
            int i;
            String str;
            String str2;
            String str3;
            CommonPropsRequest commonPropsRequest;
            UserRequest userRequest;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            String strH = null;
            if (cVarB.i()) {
                String strH2 = cVarB.h(serialDescriptor, 0);
                String strH3 = cVarB.h(serialDescriptor, 1);
                String strH4 = cVarB.h(serialDescriptor, 2);
                str = strH2;
                commonPropsRequest = (CommonPropsRequest) cVarB.s(serialDescriptor, 3, CommonPropsRequest.a.a, (Object) null);
                userRequest = (UserRequest) cVarB.s(serialDescriptor, 4, UserRequest.a.a, (Object) null);
                str3 = strH4;
                str2 = strH3;
                i = 31;
            } else {
                boolean z = true;
                int i2 = 0;
                String strH5 = null;
                String strH6 = null;
                CommonPropsRequest commonPropsRequest2 = null;
                UserRequest userRequest2 = null;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    if (iU == -1) {
                        z = false;
                    } else if (iU == 0) {
                        strH = cVarB.h(serialDescriptor, 0);
                        i2 |= 1;
                    } else if (iU == 1) {
                        strH5 = cVarB.h(serialDescriptor, 1);
                        i2 |= 2;
                    } else if (iU == 2) {
                        strH6 = cVarB.h(serialDescriptor, 2);
                        i2 |= 4;
                    } else if (iU == 3) {
                        commonPropsRequest2 = (CommonPropsRequest) cVarB.s(serialDescriptor, 3, CommonPropsRequest.a.a, commonPropsRequest2);
                        i2 |= 8;
                    } else {
                        if (iU != 4) {
                            throw new UnknownFieldException(iU);
                        }
                        userRequest2 = (UserRequest) cVarB.s(serialDescriptor, 4, UserRequest.a.a, userRequest2);
                        i2 |= 16;
                    }
                }
                i = i2;
                str = strH;
                str2 = strH5;
                str3 = strH6;
                commonPropsRequest = commonPropsRequest2;
                userRequest = userRequest2;
            }
            cVarB.c(serialDescriptor);
            return new CommonRequest(i, str, str2, str3, commonPropsRequest, userRequest, null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, CommonRequest value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            CommonRequest.a(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            Y0 y0 = Y0.a;
            return new KSerializer[]{y0, y0, y0, CommonPropsRequest.a.a, UserRequest.a.a};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public /* synthetic */ CommonRequest(int i, String str, String str2, String str3, CommonPropsRequest commonPropsRequest, UserRequest userRequest, T0 t0) {
        if (31 != (i & 31)) {
            E0.b(i, 31, a.a.getDescriptor());
        }
        this.service = str;
        this.action = str2;
        this.from = str3;
        this.props = commonPropsRequest;
        this.user = userRequest;
    }

    @JvmStatic
    public static final /* synthetic */ void a(CommonRequest self, d output, SerialDescriptor serialDesc) {
        output.n(serialDesc, 0, self.service);
        output.n(serialDesc, 1, self.action);
        output.n(serialDesc, 2, self.from);
        output.B(serialDesc, 3, CommonPropsRequest.a.a, self.props);
        output.B(serialDesc, 4, UserRequest.a.a, self.user);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommonRequest)) {
            return false;
        }
        CommonRequest commonRequest = (CommonRequest) other;
        return Intrinsics.e(this.service, commonRequest.service) && Intrinsics.e(this.action, commonRequest.action) && Intrinsics.e(this.from, commonRequest.from) && Intrinsics.e(this.props, commonRequest.props) && Intrinsics.e(this.user, commonRequest.user);
    }

    public int hashCode() {
        return (((((((this.service.hashCode() * 31) + this.action.hashCode()) * 31) + this.from.hashCode()) * 31) + this.props.hashCode()) * 31) + this.user.hashCode();
    }

    public String toString() {
        return "CommonRequest(service=" + this.service + ", action=" + this.action + ", from=" + this.from + ", props=" + this.props + ", user=" + this.user + ")";
    }

    public CommonRequest(String str, String str2, String str3, CommonPropsRequest commonPropsRequest, UserRequest userRequest) {
        Intrinsics.j(str, "service");
        Intrinsics.j(str2, "action");
        Intrinsics.j(str3, "from");
        Intrinsics.j(commonPropsRequest, "props");
        Intrinsics.j(userRequest, "user");
        this.service = str;
        this.action = str2;
        this.from = str3;
        this.props = commonPropsRequest;
        this.user = userRequest;
    }
}
