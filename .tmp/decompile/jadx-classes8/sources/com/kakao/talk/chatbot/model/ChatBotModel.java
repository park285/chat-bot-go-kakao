package com.kakao.talk.chatbot.model;

import My0.o;
import Py0.c;
import Py0.d;
import Qy0.E0;
import Qy0.J0;
import Qy0.N;
import Qy0.T0;
import Qy0.Y0;
import Qy0.i;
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

/* JADX INFO: compiled from: ChatBotModel.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001d\b\u0087\b\u0018\u0000 22\u00020\u0001:\u0002 2BS\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001e\u001a\u00020\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b \u0010!\u0012\u0004\b#\u0010$\u001a\u0004\b\"\u0010\u001aR \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\"\u0010%\u0012\u0004\b(\u0010$\u001a\u0004\b&\u0010'R \u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b&\u0010!\u0012\u0004\b*\u0010$\u001a\u0004\b)\u0010\u001aR \u0010\t\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b+\u0010!\u0012\u0004\b,\u0010$\u001a\u0004\b \u0010\u001aR\"\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b)\u0010!\u0012\u0004\b-\u0010$\u001a\u0004\b+\u0010\u001aR \u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b.\u0010/\u0012\u0004\b1\u0010$\u001a\u0004\b.\u00100¨\u00063"}, d2 = {"Lcom/kakao/talk/chatbot/model/ChatBotModel;", "", "", "seen0", "", "id", "", "profileId", "profileName", "comment", "profileImage", "", "isRecommended", "LQy0/T0;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "g", "(Lcom/kakao/talk/chatbot/model/ChatBotModel;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "getId$annotations", "()V", "J", "c", "()J", "getProfileId$annotations", "e", "getProfileName$annotations", "d", "getComment$annotations", "getProfileImage$annotations", "f", "Z", "()Z", "isRecommended$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ChatBotModel {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final long profileId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final String profileName;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final String comment;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final String profileImage;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean isRecommended;

    /* JADX INFO: compiled from: ChatBotModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/chatbot/model/ChatBotModel$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/chatbot/model/ChatBotModel;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<ChatBotModel> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: ChatBotModel.kt */
    @Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/kakao/talk/chatbot/model/ChatBotModel.$serializer", "LQy0/N;", "Lcom/kakao/talk/chatbot/model/ChatBotModel;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "c", "(Lkotlinx/serialization/encoding/Encoder;Lcom/kakao/talk/chatbot/model/ChatBotModel;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "b", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/kakao/talk/chatbot/model/ChatBotModel;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Deprecated
    public /* synthetic */ class a implements N<ChatBotModel> {
        public static final a a;
        public static final int b;
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            a = aVar;
            b = 8;
            J0 j0 = new J0("com.kakao.talk.chatbot.model.ChatBotModel", aVar, 6);
            j0.p("id", false);
            j0.p("profile_id", false);
            j0.p("profile_name", true);
            j0.p("comment", true);
            j0.p("profile_image", true);
            j0.p("is_recommended", true);
            descriptor = j0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.UnknownFieldException */
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ChatBotModel deserialize(Decoder decoder) throws UnknownFieldException {
            int i;
            boolean zC;
            long j;
            String str;
            String str2;
            String str3;
            String str4;
            Intrinsics.j(decoder, "decoder");
            SerialDescriptor serialDescriptor = descriptor;
            c cVarB = decoder.b(serialDescriptor);
            if (cVarB.i()) {
                String strH = cVarB.h(serialDescriptor, 0);
                long jD = cVarB.d(serialDescriptor, 1);
                String strH2 = cVarB.h(serialDescriptor, 2);
                String strH3 = cVarB.h(serialDescriptor, 3);
                String str5 = (String) cVarB.y(serialDescriptor, 4, Y0.a, (Object) null);
                i = 63;
                str = strH;
                zC = cVarB.C(serialDescriptor, 5);
                str3 = strH3;
                str4 = str5;
                str2 = strH2;
                j = jD;
            } else {
                long jD2 = 0;
                boolean z = true;
                boolean zC2 = false;
                String strH4 = null;
                String strH5 = null;
                String strH6 = null;
                String str6 = null;
                i = 0;
                while (z) {
                    int iU = cVarB.u(serialDescriptor);
                    switch (iU) {
                        case -1:
                            z = false;
                            continue;
                        case 0:
                            strH4 = cVarB.h(serialDescriptor, 0);
                            i |= 1;
                            continue;
                        case 1:
                            jD2 = cVarB.d(serialDescriptor, 1);
                            i |= 2;
                            break;
                        case 2:
                            strH5 = cVarB.h(serialDescriptor, 2);
                            i |= 4;
                            break;
                        case 3:
                            strH6 = cVarB.h(serialDescriptor, 3);
                            i |= 8;
                            break;
                        case 4:
                            str6 = (String) cVarB.y(serialDescriptor, 4, Y0.a, str6);
                            i |= 16;
                            break;
                        case 5:
                            zC2 = cVarB.C(serialDescriptor, 5);
                            i |= 32;
                            break;
                        default:
                            throw new UnknownFieldException(iU);
                    }
                }
                zC = zC2;
                j = jD2;
                str = strH4;
                str2 = strH5;
                str3 = strH6;
                str4 = str6;
            }
            int i2 = i;
            cVarB.c(serialDescriptor);
            return new ChatBotModel(i2, str, j, str2, str3, str4, zC, null);
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void serialize(Encoder encoder, ChatBotModel value) {
            Intrinsics.j(encoder, "encoder");
            Intrinsics.j(value, "value");
            SerialDescriptor serialDescriptor = descriptor;
            d dVarB = encoder.b(serialDescriptor);
            ChatBotModel.g(value, dVarB, serialDescriptor);
            dVarB.c(serialDescriptor);
        }

        public final KSerializer<?>[] childSerializers() {
            KSerializer<?> kSerializer = Y0.a;
            return new KSerializer[]{kSerializer, i0.a, kSerializer, kSerializer, Ny0.a.u(kSerializer), i.a};
        }

        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }
    }

    public /* synthetic */ ChatBotModel(int i, String str, long j, String str2, String str3, String str4, boolean z, T0 t0) {
        if (3 != (i & 3)) {
            E0.b(i, 3, a.a.getDescriptor());
        }
        this.id = str;
        this.profileId = j;
        if ((i & 4) == 0) {
            this.profileName = "";
        } else {
            this.profileName = str2;
        }
        if ((i & 8) == 0) {
            this.comment = "";
        } else {
            this.comment = str3;
        }
        if ((i & 16) == 0) {
            this.profileImage = null;
        } else {
            this.profileImage = str4;
        }
        if ((i & 32) == 0) {
            this.isRecommended = false;
        } else {
            this.isRecommended = z;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void g(ChatBotModel self, d output, SerialDescriptor serialDesc) {
        output.n(serialDesc, 0, self.id);
        output.s(serialDesc, 1, self.profileId);
        if (output.o(serialDesc, 2) || !Intrinsics.e(self.profileName, "")) {
            output.n(serialDesc, 2, self.profileName);
        }
        if (output.o(serialDesc, 3) || !Intrinsics.e(self.comment, "")) {
            output.n(serialDesc, 3, self.comment);
        }
        if (output.o(serialDesc, 4) || self.profileImage != null) {
            output.z(serialDesc, 4, Y0.a, self.profileImage);
        }
        if (output.o(serialDesc, 5) || self.isRecommended) {
            output.m(serialDesc, 5, self.isRecommended);
        }
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getComment() {
        return this.comment;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getProfileId() {
        return this.profileId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getProfileImage() {
        return this.profileImage;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getProfileName() {
        return this.profileName;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatBotModel)) {
            return false;
        }
        ChatBotModel chatBotModel = (ChatBotModel) other;
        return Intrinsics.e(this.id, chatBotModel.id) && this.profileId == chatBotModel.profileId && Intrinsics.e(this.profileName, chatBotModel.profileName) && Intrinsics.e(this.comment, chatBotModel.comment) && Intrinsics.e(this.profileImage, chatBotModel.profileImage) && this.isRecommended == chatBotModel.isRecommended;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getIsRecommended() {
        return this.isRecommended;
    }

    public int hashCode() {
        int iHashCode = ((((((this.id.hashCode() * 31) + Long.hashCode(this.profileId)) * 31) + this.profileName.hashCode()) * 31) + this.comment.hashCode()) * 31;
        String str = this.profileImage;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.isRecommended);
    }

    public String toString() {
        return "ChatBotModel(id=" + this.id + ", profileId=" + this.profileId + ", profileName=" + this.profileName + ", comment=" + this.comment + ", profileImage=" + this.profileImage + ", isRecommended=" + this.isRecommended + ")";
    }
}
