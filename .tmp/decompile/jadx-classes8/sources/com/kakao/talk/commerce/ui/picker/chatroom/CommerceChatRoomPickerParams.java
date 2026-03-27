package com.kakao.talk.commerce.ui.picker.chatroom;

import My0.o;
import My0.p;
import Py0.d;
import Qy0.T0;
import Qy0.X;
import com.kakao.talk.activity.friend.picker.model.PickerTitle;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: CommerceChatRoomPickerParams.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u0000 .2\u00020\u0001:\u0002!.B3\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bBC\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\n\u0010\u000fJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b+\u0010-¨\u0006/"}, d2 = {"Lcom/kakao/talk/commerce/ui/picker/chatroom/CommerceChatRoomPickerParams;", "", "Lcom/kakao/talk/commerce/ui/picker/chatroom/CommerceChatRoomPickerType;", "type", "Lcom/kakao/talk/commerce/ui/picker/chatroom/CommerceChatRoomPickerFilter;", "filter", "", "min", "Lcom/kakao/talk/activity/friend/picker/model/PickerTitle;", "title", "<init>", "(Lcom/kakao/talk/commerce/ui/picker/chatroom/CommerceChatRoomPickerType;Lcom/kakao/talk/commerce/ui/picker/chatroom/CommerceChatRoomPickerFilter;Ljava/lang/Integer;Lcom/kakao/talk/activity/friend/picker/model/PickerTitle;)V", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILcom/kakao/talk/commerce/ui/picker/chatroom/CommerceChatRoomPickerType;Lcom/kakao/talk/commerce/ui/picker/chatroom/CommerceChatRoomPickerFilter;Ljava/lang/Integer;Lcom/kakao/talk/activity/friend/picker/model/PickerTitle;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "f", "(Lcom/kakao/talk/commerce/ui/picker/chatroom/CommerceChatRoomPickerParams;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/kakao/talk/commerce/ui/picker/chatroom/CommerceChatRoomPickerType;", "e", "()Lcom/kakao/talk/commerce/ui/picker/chatroom/CommerceChatRoomPickerType;", "b", "Lcom/kakao/talk/commerce/ui/picker/chatroom/CommerceChatRoomPickerFilter;", "()Lcom/kakao/talk/commerce/ui/picker/chatroom/CommerceChatRoomPickerFilter;", "c", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "d", "Lcom/kakao/talk/activity/friend/picker/model/PickerTitle;", "()Lcom/kakao/talk/activity/friend/picker/model/PickerTitle;", "Companion", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CommerceChatRoomPickerParams {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    public static final KSerializer<Object>[] e = {CommerceChatRoomPickerType.INSTANCE.serializer(), CommerceChatRoomPickerFilter.INSTANCE.serializer(), null, null};

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final CommerceChatRoomPickerType type;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final CommerceChatRoomPickerFilter filter;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final Integer min;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final PickerTitle title;

    /* JADX INFO: compiled from: CommerceChatRoomPickerParams.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/commerce/ui/picker/chatroom/CommerceChatRoomPickerParams$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/commerce/ui/picker/chatroom/CommerceChatRoomPickerParams;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<CommerceChatRoomPickerParams> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public CommerceChatRoomPickerParams() {
        this((CommerceChatRoomPickerType) null, (CommerceChatRoomPickerFilter) null, (Integer) null, (PickerTitle) null, 15, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void f(CommerceChatRoomPickerParams self, d output, SerialDescriptor serialDesc) {
        p[] pVarArr = e;
        if (output.o(serialDesc, 0) || self.type != CommerceChatRoomPickerType.ALL) {
            output.B(serialDesc, 0, pVarArr[0], self.type);
        }
        if (output.o(serialDesc, 1) || self.filter != CommerceChatRoomPickerFilter.NONE) {
            output.B(serialDesc, 1, pVarArr[1], self.filter);
        }
        if (output.o(serialDesc, 2) || self.min != null) {
            output.z(serialDesc, 2, X.a, self.min);
        }
        if (!output.o(serialDesc, 3) && self.title == null) {
            return;
        }
        output.z(serialDesc, 3, PickerTitle.a.a, self.title);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final CommerceChatRoomPickerFilter getFilter() {
        return this.filter;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Integer getMin() {
        return this.min;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final PickerTitle getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final CommerceChatRoomPickerType getType() {
        return this.type;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommerceChatRoomPickerParams)) {
            return false;
        }
        CommerceChatRoomPickerParams commerceChatRoomPickerParams = (CommerceChatRoomPickerParams) other;
        return this.type == commerceChatRoomPickerParams.type && this.filter == commerceChatRoomPickerParams.filter && Intrinsics.e(this.min, commerceChatRoomPickerParams.min) && Intrinsics.e(this.title, commerceChatRoomPickerParams.title);
    }

    public int hashCode() {
        int iHashCode = ((this.type.hashCode() * 31) + this.filter.hashCode()) * 31;
        Integer num = this.min;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        PickerTitle pickerTitle = this.title;
        return iHashCode2 + (pickerTitle != null ? pickerTitle.hashCode() : 0);
    }

    public String toString() {
        return "CommerceChatRoomPickerParams(type=" + this.type + ", filter=" + this.filter + ", min=" + this.min + ", title=" + this.title + ")";
    }

    public /* synthetic */ CommerceChatRoomPickerParams(int i, CommerceChatRoomPickerType commerceChatRoomPickerType, CommerceChatRoomPickerFilter commerceChatRoomPickerFilter, Integer num, PickerTitle pickerTitle, T0 t0) {
        this.type = (i & 1) == 0 ? CommerceChatRoomPickerType.ALL : commerceChatRoomPickerType;
        if ((i & 2) == 0) {
            this.filter = CommerceChatRoomPickerFilter.NONE;
        } else {
            this.filter = commerceChatRoomPickerFilter;
        }
        if ((i & 4) == 0) {
            this.min = null;
        } else {
            this.min = num;
        }
        if ((i & 8) == 0) {
            this.title = null;
        } else {
            this.title = pickerTitle;
        }
    }

    public CommerceChatRoomPickerParams(CommerceChatRoomPickerType commerceChatRoomPickerType, CommerceChatRoomPickerFilter commerceChatRoomPickerFilter, Integer num, PickerTitle pickerTitle) {
        Intrinsics.j(commerceChatRoomPickerType, "type");
        Intrinsics.j(commerceChatRoomPickerFilter, "filter");
        this.type = commerceChatRoomPickerType;
        this.filter = commerceChatRoomPickerFilter;
        this.min = num;
        this.title = pickerTitle;
    }

    public /* synthetic */ CommerceChatRoomPickerParams(CommerceChatRoomPickerType commerceChatRoomPickerType, CommerceChatRoomPickerFilter commerceChatRoomPickerFilter, Integer num, PickerTitle pickerTitle, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? CommerceChatRoomPickerType.ALL : commerceChatRoomPickerType, (i & 2) != 0 ? CommerceChatRoomPickerFilter.NONE : commerceChatRoomPickerFilter, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : pickerTitle);
    }
}
