package com.kakao.talk.bubble.leverage.model.content;

import My0.n;
import My0.o;
import My0.p;
import Py0.d;
import Qy0.T0;
import Qy0.f;
import Ry0.C1118q;
import com.kakao.talk.bubble.leverage.model.Content;
import com.kakao.talk.bubble.leverage.model.component.ButtonListItem;
import com.kakao.talk.bubble.leverage.model.component.Profile;
import com.kakao.talk.bubble.leverage.model.component.Social;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: ProfileContent.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@o
@n("profile")
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u001e\b\u0087\b\u0018\u0000 <2\u00020\u0001:\u0002=<B1\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nB?\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000fJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020\u00182\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b\"\u0010#R*\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b$\u0010%\u0012\u0004\b*\u0010+\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R*\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b,\u0010-\u0012\u0004\b2\u0010+\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R(\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b3\u00104\u0012\u0004\b7\u0010+\u001a\u0004\b5\u00106R$\u00109\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002@\u0002X\u0083\u000e¢\u0006\f\n\u0004\b\u0019\u00104\u0012\u0004\b8\u0010+R\u0019\u0010;\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b:\u00106¨\u0006>"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/content/ProfileContent;", "Lcom/kakao/talk/bubble/leverage/model/Content;", "Lcom/kakao/talk/bubble/leverage/model/component/Profile;", "profile", "Lcom/kakao/talk/bubble/leverage/model/component/Social;", "social", "", "Lcom/kakao/talk/bubble/leverage/model/component/ButtonListItem;", "buttonListParam", "<init>", "(Lcom/kakao/talk/bubble/leverage/model/component/Profile;Lcom/kakao/talk/bubble/leverage/model/component/Social;Ljava/util/List;)V", "", "seen0", "LQy0/T0;", "serializationConstructorMarker", "(ILcom/kakao/talk/bubble/leverage/model/component/Profile;Lcom/kakao/talk/bubble/leverage/model/component/Social;Ljava/util/List;LQy0/T0;)V", "self", "LPy0/d;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "k", "(Lcom/kakao/talk/bubble/leverage/model/content/ProfileContent;LPy0/d;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "", "e", "()Z", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "b", "Lcom/kakao/talk/bubble/leverage/model/component/Profile;", "i", "()Lcom/kakao/talk/bubble/leverage/model/component/Profile;", "setProfile", "(Lcom/kakao/talk/bubble/leverage/model/component/Profile;)V", "getProfile$annotations", "()V", "c", "Lcom/kakao/talk/bubble/leverage/model/component/Social;", "j", "()Lcom/kakao/talk/bubble/leverage/model/component/Social;", "setSocial", "(Lcom/kakao/talk/bubble/leverage/model/component/Social;)V", "getSocial$annotations", "d", "Ljava/util/List;", "getButtonListParam", "()Ljava/util/List;", "getButtonListParam$annotations", "getValidButtonList$annotations", "validButtonList", "h", "buttonList", "Companion", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ProfileContent extends Content {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int f = 8;

    @JvmField
    public static final KSerializer<Object>[] g = {null, null, new f<>(ButtonListItem.a.a)};

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public Profile profile;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public Social social;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final List<ButtonListItem> buttonListParam;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public List<ButtonListItem> validButtonList;

    /* JADX INFO: compiled from: ProfileContent.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/bubble/leverage/model/content/ProfileContent$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/kakao/talk/bubble/leverage/model/content/ProfileContent;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion() {
        }

        public final KSerializer<ProfileContent> serializer() {
            return a.a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public ProfileContent() {
        this((Profile) null, (Social) null, (List) null, 7, (DefaultConstructorMarker) null);
    }

    @JvmStatic
    public static final /* synthetic */ void k(ProfileContent self, d output, SerialDescriptor serialDesc) {
        Content.f(self, output, serialDesc);
        p[] pVarArr = g;
        if (output.o(serialDesc, 0) || self.profile != null) {
            output.z(serialDesc, 0, Profile.a.a, self.profile);
        }
        if (output.o(serialDesc, 1) || self.social != null) {
            output.z(serialDesc, 1, Social.a.a, self.social);
        }
        if (!output.o(serialDesc, 2) && self.buttonListParam == null) {
            return;
        }
        output.z(serialDesc, 2, pVarArr[2], self.buttonListParam);
    }

    @Override // com.kakao.talk.bubble.leverage.model.Content
    public boolean e() {
        h();
        Profile profile = this.profile;
        if (profile != null) {
            return profile.isValid();
        }
        return false;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProfileContent)) {
            return false;
        }
        ProfileContent profileContent = (ProfileContent) other;
        return Intrinsics.e(this.profile, profileContent.profile) && Intrinsics.e(this.social, profileContent.social) && Intrinsics.e(this.buttonListParam, profileContent.buttonListParam);
    }

    public final List<ButtonListItem> h() {
        if (this.validButtonList == null) {
            this.validButtonList = C1118q.y(this.buttonListParam);
        }
        return this.validButtonList;
    }

    public int hashCode() {
        Profile profile = this.profile;
        int iHashCode = (profile == null ? 0 : profile.hashCode()) * 31;
        Social social = this.social;
        int iHashCode2 = (iHashCode + (social == null ? 0 : social.hashCode())) * 31;
        List<ButtonListItem> list = this.buttonListParam;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final Profile getProfile() {
        return this.profile;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final Social getSocial() {
        return this.social;
    }

    public String toString() {
        return "ProfileContent(profile=" + this.profile + ", social=" + this.social + ", buttonListParam=" + this.buttonListParam + ")";
    }

    public /* synthetic */ ProfileContent(int i, Profile profile, Social social, List list, T0 t0) {
        super(i, t0);
        if ((i & 1) == 0) {
            this.profile = null;
        } else {
            this.profile = profile;
        }
        if ((i & 2) == 0) {
            this.social = null;
        } else {
            this.social = social;
        }
        if ((i & 4) == 0) {
            this.buttonListParam = null;
        } else {
            this.buttonListParam = list;
        }
        this.validButtonList = null;
    }

    public /* synthetic */ ProfileContent(Profile profile, Social social, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : profile, (i & 2) != 0 ? null : social, (i & 4) != 0 ? null : list);
    }

    public ProfileContent(Profile profile, Social social, List<ButtonListItem> list) {
        this.profile = profile;
        this.social = social;
        this.buttonListParam = list;
    }
}
