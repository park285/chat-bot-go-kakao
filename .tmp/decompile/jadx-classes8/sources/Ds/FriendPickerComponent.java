package Ds;

import RA.c0;
import com.kakao.talk.activity.friend.picker.model.FriendPickerId;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ri.p;
import ry0.K;
import ti.o;

/* JADX INFO: renamed from: Ds.a, reason: from toString */
/* JADX INFO: compiled from: FriendPickerComponent.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u001e\u0010\u0006\u001a\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R/\u0010\u0006\u001a\u001a\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0005\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001f\u0010!\u001a\u0004\b\u001d\u0010\"R\u001f\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%¨\u0006&"}, d2 = {"LDs/a;", "", "Lkotlin/Function2;", "LRA/c0;", "Lry0/K;", "Lqi/c;", "itemFactoryCreator", "Lsi/a;", "selectHandler", "Lri/p;", "resourcesProvider", "Lti/o;", "Lcom/kakao/talk/activity/friend/picker/model/FriendPickerId$User;", "submitter", "<init>", "(Lkotlin/jvm/functions/Function2;Lsi/a;Lri/p;Lti/o;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lkotlin/jvm/functions/Function2;", "()Lkotlin/jvm/functions/Function2;", "b", "Lsi/a;", "c", "()Lsi/a;", "Lri/p;", "()Lri/p;", "d", "Lti/o;", "()Lti/o;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class FriendPickerComponent {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final Function2<c0, K, qi.c<?>> itemFactoryCreator;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final si.a selectHandler;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final p resourcesProvider;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final o<FriendPickerId.User> submitter;

    public FriendPickerComponent(Function2<? super c0, ? super K, ? extends qi.c<?>> function2, si.a aVar, p pVar, o<FriendPickerId.User> oVar) {
        this.itemFactoryCreator = function2;
        this.selectHandler = aVar;
        this.resourcesProvider = pVar;
        this.submitter = oVar;
    }

    public final Function2<c0, K, qi.c<?>> a() {
        return this.itemFactoryCreator;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final p getResourcesProvider() {
        return this.resourcesProvider;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final si.a getSelectHandler() {
        return this.selectHandler;
    }

    public final o<FriendPickerId.User> d() {
        return this.submitter;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FriendPickerComponent)) {
            return false;
        }
        FriendPickerComponent friendPickerComponent = (FriendPickerComponent) other;
        return Intrinsics.e(this.itemFactoryCreator, friendPickerComponent.itemFactoryCreator) && Intrinsics.e(this.selectHandler, friendPickerComponent.selectHandler) && Intrinsics.e(this.resourcesProvider, friendPickerComponent.resourcesProvider) && Intrinsics.e(this.submitter, friendPickerComponent.submitter);
    }

    public int hashCode() {
        Function2<c0, K, qi.c<?>> function2 = this.itemFactoryCreator;
        int iHashCode = (function2 == null ? 0 : function2.hashCode()) * 31;
        si.a aVar = this.selectHandler;
        int iHashCode2 = (iHashCode + (aVar == null ? 0 : aVar.hashCode())) * 31;
        p pVar = this.resourcesProvider;
        int iHashCode3 = (iHashCode2 + (pVar == null ? 0 : pVar.hashCode())) * 31;
        o<FriendPickerId.User> oVar = this.submitter;
        return iHashCode3 + (oVar != null ? oVar.hashCode() : 0);
    }

    public String toString() {
        return "FriendPickerComponent(itemFactoryCreator=" + this.itemFactoryCreator + ", selectHandler=" + this.selectHandler + ", resourcesProvider=" + this.resourcesProvider + ", submitter=" + this.submitter + ")";
    }
}
