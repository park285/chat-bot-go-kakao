package ry0;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: sp.a, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: CommerceGiftMiniWebViewViewModel.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0011R'\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u000fR\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001d\u001a\u0004\b\u001e\u0010\u000fR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001d\u001a\u0004\b\u0016\u0010\u000f¨\u0006\u001f"}, d2 = {"Lsp/a;", "", "", "inputChannelId", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "receiversInfo", "", "intickerId", "linkifyId", "chatId", "<init>", "(ILjava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", "Ljava/util/ArrayList;", "e", "()Ljava/util/ArrayList;", "c", "Ljava/lang/String;", "d", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CommerceData {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final int inputChannelId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final ArrayList<Long> receiversInfo;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final String intickerId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final String linkifyId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final String chatId;

    public CommerceData(int i, ArrayList<Long> arrayList, String str, String str2, String str3) {
        Intrinsics.j(arrayList, "receiversInfo");
        this.inputChannelId = i;
        this.receiversInfo = arrayList;
        this.intickerId = str;
        this.linkifyId = str2;
        this.chatId = str3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getChatId() {
        return this.chatId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getInputChannelId() {
        return this.inputChannelId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getIntickerId() {
        return this.intickerId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getLinkifyId() {
        return this.linkifyId;
    }

    public final ArrayList<Long> e() {
        return this.receiversInfo;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommerceData)) {
            return false;
        }
        CommerceData commerceData = (CommerceData) other;
        return this.inputChannelId == commerceData.inputChannelId && Intrinsics.e(this.receiversInfo, commerceData.receiversInfo) && Intrinsics.e(this.intickerId, commerceData.intickerId) && Intrinsics.e(this.linkifyId, commerceData.linkifyId) && Intrinsics.e(this.chatId, commerceData.chatId);
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.inputChannelId) * 31) + this.receiversInfo.hashCode()) * 31;
        String str = this.intickerId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.linkifyId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.chatId;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "CommerceData(inputChannelId=" + this.inputChannelId + ", receiversInfo=" + this.receiversInfo + ", intickerId=" + this.intickerId + ", linkifyId=" + this.linkifyId + ", chatId=" + this.chatId + ")";
    }
}
