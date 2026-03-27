package com.kakao.talk.chatbot.model;

import My0.o;
import Py0.d;
import Qy0.T0;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: ChatBotGuideModel.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0002\u0015\u001eB%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007B9\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018R \u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0017\u0010\u0016\u0012\u0004\b\u001b\u0010\u001a\u001a\u0004\b\u0015\u0010\u0018R \u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001c\u0010\u0016\u0012\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001c\u0010\u0018¨\u0006\u001f"}, d2 = {"Lcom/kakao/talk/chatbot/model/ChatBotGuideModelResponse;", "", "", "contents", "comment", "corporateName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "d", "(Lcom/kakao/talk/chatbot/model/ChatBotGuideModelResponse;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "getContents$annotations", "()V", "getComment$annotations", "c", "getCorporateName$annotations", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatBotGuideModelResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String contents;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String comment;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final String corporateName;

    /* JADX INFO: compiled from: ChatBotGuideModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/chatbot/model/ChatBotGuideModelResponse$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/chatbot/model/ChatBotGuideModelResponse;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<ChatBotGuideModelResponse> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public ChatBotGuideModelResponse() {
        this((String) null, (String) null, (String) null, 7, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void d(ChatBotGuideModelResponse self, d output, SerialDescriptor serialDesc) {
        if (output.o(serialDesc, 0) || !Intrinsics.e(self.contents, "")) {
            output.n(serialDesc, 0, self.contents);
        }
        if (output.o(serialDesc, 1) || !Intrinsics.e(self.comment, "")) {
            output.n(serialDesc, 1, self.comment);
        }
        if (!output.o(serialDesc, 2) && Intrinsics.e(self.corporateName, "")) {
            return;
        }
        output.n(serialDesc, 2, self.corporateName);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getComment() {
        return this.comment;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getContents() {
        return this.contents;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getCorporateName() {
        return this.corporateName;
    }

    public /* synthetic */ ChatBotGuideModelResponse(int i, String str, String str2, String str3, T0 t0) {
        if ((i & 1) == 0) {
            this.contents = "";
        } else {
            this.contents = str;
        }
        if ((i & 2) == 0) {
            this.comment = "";
        } else {
            this.comment = str2;
        }
        if ((i & 4) == 0) {
            this.corporateName = "";
        } else {
            this.corporateName = str3;
        }
    }

    public ChatBotGuideModelResponse(String str, String str2, String str3) {
        Intrinsics.j(str, "contents");
        Intrinsics.j(str2, "comment");
        Intrinsics.j(str3, "corporateName");
        this.contents = str;
        this.comment = str2;
        this.corporateName = str3;
    }

    public /* synthetic */ ChatBotGuideModelResponse(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3);
    }
}
