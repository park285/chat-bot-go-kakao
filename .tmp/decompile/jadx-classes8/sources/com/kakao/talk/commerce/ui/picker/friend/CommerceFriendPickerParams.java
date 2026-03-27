package com.kakao.talk.commerce.ui.picker.friend;

import My0.o;
import My0.p;
import Py0.d;
import Qy0.T0;
import com.kakao.talk.activity.friend.picker.model.PickerTitle;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: CommerceFriendPickerParams.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001c\b\u0087\b\u0018\u0000 42\u00020\u0001:\u0002#4BE\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fBQ\b\u0010\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u000e\u0010\u0013J'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010!\u001a\u00020\n2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b&\u0010+R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b%\u0010,\u001a\u0004\b)\u0010-R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b(\u0010.\u001a\u0004\b/\u00100R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b1\u00103¨\u00065"}, d2 = {"Lcom/kakao/talk/commerce/ui/picker/friend/CommerceFriendPickerParams;", "", "", "max", "", "receivers", "", "chatId", "Lcom/kakao/talk/commerce/ui/picker/friend/CommerceChatType;", "chatType", "", "isShowMe", "Lcom/kakao/talk/activity/friend/picker/model/PickerTitle;", "title", "<init>", "(ILjava/lang/String;JLcom/kakao/talk/commerce/ui/picker/friend/CommerceChatType;ZLcom/kakao/talk/activity/friend/picker/model/PickerTitle;)V", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(IILjava/lang/String;JLcom/kakao/talk/commerce/ui/picker/friend/CommerceChatType;ZLcom/kakao/talk/activity/friend/picker/model/PickerTitle;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "h", "(Lcom/kakao/talk/commerce/ui/picker/friend/CommerceFriendPickerParams;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "I", "d", "b", "Ljava/lang/String;", "e", "c", "J", "()J", "Lcom/kakao/talk/commerce/ui/picker/friend/CommerceChatType;", "()Lcom/kakao/talk/commerce/ui/picker/friend/CommerceChatType;", "Z", "g", "()Z", "f", "Lcom/kakao/talk/activity/friend/picker/model/PickerTitle;", "()Lcom/kakao/talk/activity/friend/picker/model/PickerTitle;", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CommerceFriendPickerParams {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    public static final KSerializer<Object>[] g = {null, null, null, CommerceChatType.INSTANCE.serializer(), null, null};

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final int max;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String receivers;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final long chatId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final CommerceChatType chatType;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean isShowMe;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final PickerTitle title;

    /* JADX INFO: compiled from: CommerceFriendPickerParams.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/commerce/ui/picker/friend/CommerceFriendPickerParams$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/commerce/ui/picker/friend/CommerceFriendPickerParams;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<CommerceFriendPickerParams> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public CommerceFriendPickerParams() {
        this(0, (String) null, 0L, (CommerceChatType) null, false, (PickerTitle) null, 63, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void h(CommerceFriendPickerParams self, d output, SerialDescriptor serialDesc) {
        p[] pVarArr = g;
        if (output.o(serialDesc, 0) || self.max != 0) {
            output.l(serialDesc, 0, self.max);
        }
        if (output.o(serialDesc, 1) || !Intrinsics.e(self.receivers, "")) {
            output.n(serialDesc, 1, self.receivers);
        }
        if (output.o(serialDesc, 2) || self.chatId != 0) {
            output.s(serialDesc, 2, self.chatId);
        }
        if (output.o(serialDesc, 3) || self.chatType != CommerceChatType.NONE) {
            output.B(serialDesc, 3, pVarArr[3], self.chatType);
        }
        if (output.o(serialDesc, 4) || !self.isShowMe) {
            output.m(serialDesc, 4, self.isShowMe);
        }
        if (!output.o(serialDesc, 5) && self.title == null) {
            return;
        }
        output.z(serialDesc, 5, PickerTitle.a.a, self.title);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getChatId() {
        return this.chatId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final CommerceChatType getChatType() {
        return this.chatType;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getMax() {
        return this.max;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getReceivers() {
        return this.receivers;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommerceFriendPickerParams)) {
            return false;
        }
        CommerceFriendPickerParams commerceFriendPickerParams = (CommerceFriendPickerParams) other;
        return this.max == commerceFriendPickerParams.max && Intrinsics.e(this.receivers, commerceFriendPickerParams.receivers) && this.chatId == commerceFriendPickerParams.chatId && this.chatType == commerceFriendPickerParams.chatType && this.isShowMe == commerceFriendPickerParams.isShowMe && Intrinsics.e(this.title, commerceFriendPickerParams.title);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final PickerTitle getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getIsShowMe() {
        return this.isShowMe;
    }

    public int hashCode() {
        int iHashCode = ((((((((Integer.hashCode(this.max) * 31) + this.receivers.hashCode()) * 31) + Long.hashCode(this.chatId)) * 31) + this.chatType.hashCode()) * 31) + Boolean.hashCode(this.isShowMe)) * 31;
        PickerTitle pickerTitle = this.title;
        return iHashCode + (pickerTitle == null ? 0 : pickerTitle.hashCode());
    }

    public String toString() {
        return "CommerceFriendPickerParams(max=" + this.max + ", receivers=" + this.receivers + ", chatId=" + this.chatId + ", chatType=" + this.chatType + ", isShowMe=" + this.isShowMe + ", title=" + this.title + ")";
    }

    public /* synthetic */ CommerceFriendPickerParams(int i, int i2, String str, long j, CommerceChatType commerceChatType, boolean z, PickerTitle pickerTitle, T0 t0) {
        this.max = (i & 1) == 0 ? 0 : i2;
        if ((i & 2) == 0) {
            this.receivers = "";
        } else {
            this.receivers = str;
        }
        if ((i & 4) == 0) {
            this.chatId = 0L;
        } else {
            this.chatId = j;
        }
        if ((i & 8) == 0) {
            this.chatType = CommerceChatType.NONE;
        } else {
            this.chatType = commerceChatType;
        }
        if ((i & 16) == 0) {
            this.isShowMe = true;
        } else {
            this.isShowMe = z;
        }
        if ((i & 32) == 0) {
            this.title = null;
        } else {
            this.title = pickerTitle;
        }
    }

    public CommerceFriendPickerParams(int i, String str, long j, CommerceChatType commerceChatType, boolean z, PickerTitle pickerTitle) {
        Intrinsics.j(str, "receivers");
        Intrinsics.j(commerceChatType, "chatType");
        this.max = i;
        this.receivers = str;
        this.chatId = j;
        this.chatType = commerceChatType;
        this.isShowMe = z;
        this.title = pickerTitle;
    }

    public /* synthetic */ CommerceFriendPickerParams(int i, String str, long j, CommerceChatType commerceChatType, boolean z, PickerTitle pickerTitle, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? 0L : j, (i2 & 8) != 0 ? CommerceChatType.NONE : commerceChatType, (i2 & 16) != 0 ? true : z, (i2 & 32) != 0 ? null : pickerTitle);
    }
}
