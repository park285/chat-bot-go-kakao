package com.kakao.talk.drawer.model.chatlog;

import My0.o;
import Py0.c;
import Py0.d;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.Y0;
import Qy0.i0;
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

/* JADX INFO: compiled from: DrawerChatInfo.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0002\u001e(B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bB7\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u0012\u0004\b\"\u0010#\u001a\u0004\b \u0010!R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b$\u0010%\u0012\u0004\b&\u0010#\u001a\u0004\b\u001e\u0010\u0017R \u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b \u0010%\u0012\u0004\b'\u0010#\u001a\u0004\b$\u0010\u0017¨\u0006)"}, d2 = {"Lcom/kakao/talk/drawer/model/chatlog/DrawerChatInfoMember;", "", "", "userId", "", "nickName", "profileImageUrl", "<init>", "(JLjava/lang/String;Ljava/lang/String;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(IJLjava/lang/String;Ljava/lang/String;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "d", "(Lcom/kakao/talk/drawer/model/chatlog/DrawerChatInfoMember;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "c", "()J", "getUserId$annotations", "()V", "b", "Ljava/lang/String;", "getNickName$annotations", "getProfileImageUrl$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DrawerChatInfoMember {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final long userId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String nickName;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final String profileImageUrl;

    /* JADX INFO: compiled from: DrawerChatInfo.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/drawer/model/chatlog/DrawerChatInfoMember$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/drawer/model/chatlog/DrawerChatInfoMember;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<DrawerChatInfoMember> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: DrawerChatInfo.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/drawer/model/chatlog/DrawerChatInfoMember.$serializer", "LQy0/N;", "Lcom/kakao/talk/drawer/model/chatlog/DrawerChatInfoMember;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/drawer/model/chatlog/DrawerChatInfoMember;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/drawer/model/chatlog/DrawerChatInfoMember;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<DrawerChatInfoMember> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.drawer.model.chatlog.DrawerChatInfoMember", aVar, 3);
            j0.p("userId", true);
            j0.p("nickName", true);
            j0.p("profileImageUrl", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final DrawerChatInfoMember deserialize(Decoder decoder) throws UnknownFieldException {
            String strH;
            String strH2;
            int i;
            long j;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            if (cVarB.i()) {
                long jD = cVarB.d(serialDescriptor, 0);
                strH = cVarB.h(serialDescriptor, 1);
                strH2 = cVarB.h(serialDescriptor, 2);
                i = 7;
                j = jD;
            } else {
                strH = null;
                boolean z = true;
                long jD2 = 0;
                String strH3 = null;
                int i2 = 0;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    if (iU == -1) {
                        z = false;
                    } else if (iU == 0) {
                        jD2 = cVarB.d(serialDescriptor, 0);
                        i2 |= 1;
                    } else if (iU == 1) {
                        strH = cVarB.h(serialDescriptor, 1);
                        i2 |= 2;
                    } else {
                        if (iU != 2) {
                            throw new UnknownFieldException(iU);
                        }
                        strH3 = cVarB.h(serialDescriptor, 2);
                        i2 |= 4;
                    }
                }
                strH2 = strH3;
                i = i2;
                j = jD2;
            }
            String str = strH;
            cVarB.c(serialDescriptor);
            return new DrawerChatInfoMember(i, j, str, strH2, (T0) null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, DrawerChatInfoMember value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            DrawerChatInfoMember.d(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            Y0 y0 = Y0.a;
            return new KSerializer[]{i0.a, y0, y0};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public DrawerChatInfoMember() {
        this(0L, (String) null, (String) null, 7, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void d(DrawerChatInfoMember self, d output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc, 0) || self.userId != 0) {
            output.s(serialDesc, 0, self.userId);
        }
        if (output.o(serialDesc, 1) || !Intrinsics.e(self.nickName, "")) {
            output.n(serialDesc, 1, self.nickName);
        }
        if (!output.o(serialDesc, 2) && Intrinsics.e(self.profileImageUrl, "")) {
            return;
        }
        output.n(serialDesc, 2, self.profileImageUrl);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getNickName() {
        return this.nickName;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getProfileImageUrl() {
        return this.profileImageUrl;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getUserId() {
        return this.userId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DrawerChatInfoMember)) {
            return false;
        }
        DrawerChatInfoMember drawerChatInfoMember = (DrawerChatInfoMember) other;
        return this.userId == drawerChatInfoMember.userId && Intrinsics.e(this.nickName, drawerChatInfoMember.nickName) && Intrinsics.e(this.profileImageUrl, drawerChatInfoMember.profileImageUrl);
    }

    public int hashCode() {
        return (((Long.hashCode(this.userId) * 31) + this.nickName.hashCode()) * 31) + this.profileImageUrl.hashCode();
    }

    public String toString() {
        return "DrawerChatInfoMember(userId=" + this.userId + ", nickName=" + this.nickName + ", profileImageUrl=" + this.profileImageUrl + ")";
    }

    public /* synthetic */ DrawerChatInfoMember(int i, long j, String str, String str2, T0 t0) {
        this.userId = (i & 1) == 0 ? 0L : j;
        if ((i & 2) == 0) {
            this.nickName = "";
        } else {
            this.nickName = str;
        }
        if ((i & 4) == 0) {
            this.profileImageUrl = "";
        } else {
            this.profileImageUrl = str2;
        }
    }

    public DrawerChatInfoMember(long j, String str, String str2) {
        Intrinsics.j(str, "nickName");
        Intrinsics.j(str2, "profileImageUrl");
        this.userId = j;
        this.nickName = str;
        this.profileImageUrl = str2;
    }

    public /* synthetic */ DrawerChatInfoMember(long j, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? "" : str2);
    }
}
