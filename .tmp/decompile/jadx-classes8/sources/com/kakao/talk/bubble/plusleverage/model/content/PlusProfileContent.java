package com.kakao.talk.bubble.plusleverage.model.content;

import My0.o;
import My0.p;
import Py0.d;
import Qy0.T0;
import Qy0.f;
import Ry0.C2534m;
import com.kakao.talk.bubble.plusleverage.model.PlusContent;
import com.kakao.talk.bubble.plusleverage.model.component.PlusButtonListItem;
import com.kakao.talk.bubble.plusleverage.model.component.PlusProfile;
import com.kakao.talk.bubble.plusleverage.model.component.PlusSocial;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: PlusProfileContent.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0007\u0018\u0000 62\u00020\u0001:\u000276B1\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nBO\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\t\u0010\u0011J'\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001d\u0010\u001e\u0012\u0004\b#\u0010$\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R*\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b%\u0010&\u0012\u0004\b+\u0010$\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R(\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b,\u0010-\u0012\u0004\b0\u0010$\u001a\u0004\b.\u0010/R0\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068F@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\u001b\u0010-\u0012\u0004\b4\u0010$\u001a\u0004\b1\u0010/\"\u0004\b2\u00103R\u001e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010-¨\u00068"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/content/PlusProfileContent;", "Lcom/kakao/talk/bubble/plusleverage/model/PlusContent;", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusProfile;", "profile", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusSocial;", "social", "", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusButtonListItem;", "buttonListParam", "<init>", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusProfile;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusSocial;Ljava/util/List;)V", "", "seen0", "buttonList", "validButtonList", "LQy0/T0;", "serializationConstructorMarker", "(ILcom/kakao/talk/bubble/plusleverage/model/component/PlusProfile;Lcom/kakao/talk/bubble/plusleverage/model/component/PlusSocial;Ljava/util/List;Ljava/util/List;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "i", "(Lcom/kakao/talk/bubble/plusleverage/model/content/PlusProfileContent;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "e", "()Z", "b", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusProfile;", "getProfile", "()Lcom/kakao/talk/bubble/plusleverage/model/component/PlusProfile;", "setProfile", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusProfile;)V", "getProfile$annotations", "()V", "c", "Lcom/kakao/talk/bubble/plusleverage/model/component/PlusSocial;", "getSocial", "()Lcom/kakao/talk/bubble/plusleverage/model/component/PlusSocial;", "setSocial", "(Lcom/kakao/talk/bubble/plusleverage/model/component/PlusSocial;)V", "getSocial$annotations", "d", "Ljava/util/List;", "getButtonListParam", "()Ljava/util/List;", "getButtonListParam$annotations", "h", "setButtonList", "(Ljava/util/List;)V", "getButtonList$annotations", "f", "Companion", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PlusProfileContent extends PlusContent {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int g = 8;

    @JvmField
    public static final KSerializer<Object>[] h;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public PlusProfile profile;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public PlusSocial social;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final List<PlusButtonListItem> buttonListParam;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public List<PlusButtonListItem> buttonList;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public List<PlusButtonListItem> validButtonList;

    /* JADX INFO: compiled from: PlusProfileContent.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/model/content/PlusProfileContent$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/plusleverage/model/content/PlusProfileContent;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<PlusProfileContent> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        PlusButtonListItem.a aVar = PlusButtonListItem.a.a;
        h = new KSerializer[]{null, null, new f<>(aVar), new f<>(aVar)};
    }

    public PlusProfileContent() {
        this(null, null, null, 7, null);
    }

    @JvmStatic
    public static final /* synthetic */ void i(PlusProfileContent self, d output, SerialDescriptor serialDesc) {
        PlusContent.f(self, output, serialDesc);
        p[] pVarArr = h;
        if (output.o(serialDesc, 0) || self.profile != null) {
            output.z(serialDesc, 0, PlusProfile.a.a, self.profile);
        }
        if (output.o(serialDesc, 1) || self.social != null) {
            output.z(serialDesc, 1, PlusSocial.a.a, self.social);
        }
        if (output.o(serialDesc, 2) || !Intrinsics.e(self.h(), self.buttonListParam)) {
            output.z(serialDesc, 2, pVarArr[2], self.h());
        }
        if (!output.o(serialDesc, 3) && self.validButtonList == null) {
            return;
        }
        output.z(serialDesc, 3, pVarArr[3], self.validButtonList);
    }

    @Override // com.kakao.talk.bubble.plusleverage.model.PlusContent
    public boolean e() {
        h();
        PlusProfile plusProfile = this.profile;
        return plusProfile != null && plusProfile.isValid();
    }

    public final List<PlusButtonListItem> h() {
        if (this.validButtonList == null) {
            this.validButtonList = C2534m.p(this.buttonList);
        }
        return this.validButtonList;
    }

    public /* synthetic */ PlusProfileContent(int i, PlusProfile plusProfile, PlusSocial plusSocial, List list, List list2, T0 t0) {
        super(i, t0);
        if ((i & 1) == 0) {
            this.profile = null;
        } else {
            this.profile = plusProfile;
        }
        if ((i & 2) == 0) {
            this.social = null;
        } else {
            this.social = plusSocial;
        }
        this.buttonListParam = null;
        if ((i & 4) == 0) {
            this.buttonList = null;
        } else {
            this.buttonList = list;
        }
        if ((i & 8) == 0) {
            this.validButtonList = null;
        } else {
            this.validButtonList = list2;
        }
    }

    public /* synthetic */ PlusProfileContent(PlusProfile plusProfile, PlusSocial plusSocial, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : plusProfile, (i & 2) != 0 ? null : plusSocial, (i & 4) != 0 ? null : list);
    }

    public PlusProfileContent(PlusProfile plusProfile, PlusSocial plusSocial, List<PlusButtonListItem> list) {
        this.profile = plusProfile;
        this.social = plusSocial;
        this.buttonListParam = list;
        this.buttonList = list;
    }
}
