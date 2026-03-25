package Ro;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Ro.a, reason: from toString */
/* JADX INFO: compiled from: AiChatBotGuideUiModel.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\t¨\u0006\u0015"}, d2 = {"LRo/a;", "", "", "chatBotGuide", "chatBotDescription", "chatBotCorporateName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", "b", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AiChatBotGuideUiModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String chatBotGuide;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String chatBotDescription;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final String chatBotCorporateName;

    public AiChatBotGuideUiModel(String str, String str2, String str3) {
        Intrinsics.j(str, "chatBotGuide");
        Intrinsics.j(str2, "chatBotDescription");
        Intrinsics.j(str3, "chatBotCorporateName");
        this.chatBotGuide = str;
        this.chatBotDescription = str2;
        this.chatBotCorporateName = str3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getChatBotCorporateName() {
        return this.chatBotCorporateName;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getChatBotDescription() {
        return this.chatBotDescription;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getChatBotGuide() {
        return this.chatBotGuide;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AiChatBotGuideUiModel)) {
            return false;
        }
        AiChatBotGuideUiModel aiChatBotGuideUiModel = (AiChatBotGuideUiModel) other;
        return Intrinsics.e(this.chatBotGuide, aiChatBotGuideUiModel.chatBotGuide) && Intrinsics.e(this.chatBotDescription, aiChatBotGuideUiModel.chatBotDescription) && Intrinsics.e(this.chatBotCorporateName, aiChatBotGuideUiModel.chatBotCorporateName);
    }

    public int hashCode() {
        return (((this.chatBotGuide.hashCode() * 31) + this.chatBotDescription.hashCode()) * 31) + this.chatBotCorporateName.hashCode();
    }

    public String toString() {
        return "AiChatBotGuideUiModel(chatBotGuide=" + this.chatBotGuide + ", chatBotDescription=" + this.chatBotDescription + ", chatBotCorporateName=" + this.chatBotCorporateName + ")";
    }
}
