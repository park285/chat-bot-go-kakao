package Ro;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Ro.h, reason: from toString */
/* JADX INFO: compiled from: ChatBotRankingModel.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u001a\u0010\fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u0016\u0010\f¨\u0006\u001c"}, d2 = {"LRo/h;", "", "", "botId", "", "profileId", "profileName", "thumbnailUrl", "description", "<init>", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "Ljava/lang/Long;", "c", "()Ljava/lang/Long;", "d", "e", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ChatBotRankingModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String botId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final Long profileId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final String profileName;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final String thumbnailUrl;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final String description;

    public ChatBotRankingModel(String str, Long l, String str2, String str3, String str4) {
        this.botId = str;
        this.profileId = l;
        this.profileName = str2;
        this.thumbnailUrl = str3;
        this.description = str4;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getBotId() {
        return this.botId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Long getProfileId() {
        return this.profileId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getProfileName() {
        return this.profileName;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatBotRankingModel)) {
            return false;
        }
        ChatBotRankingModel chatBotRankingModel = (ChatBotRankingModel) other;
        return Intrinsics.e(this.botId, chatBotRankingModel.botId) && Intrinsics.e(this.profileId, chatBotRankingModel.profileId) && Intrinsics.e(this.profileName, chatBotRankingModel.profileName) && Intrinsics.e(this.thumbnailUrl, chatBotRankingModel.thumbnailUrl) && Intrinsics.e(this.description, chatBotRankingModel.description);
    }

    public int hashCode() {
        String str = this.botId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.profileId;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.profileName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.thumbnailUrl;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.description;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "ChatBotRankingModel(botId=" + this.botId + ", profileId=" + this.profileId + ", profileName=" + this.profileName + ", thumbnailUrl=" + this.thumbnailUrl + ", description=" + this.description + ")";
    }
}
