package Fo;

import Eo.m;
import android.annotation.SuppressLint;
import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.theme.widget.ThemeView;
import com.kakao.talk.widget.ProfileTextView;
import es.C2265m0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Fo.b, reason: from toString */
/* JADX INFO: compiled from: AllMentionViewHolder.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"LFo/b;", "LFo/d;", "LEo/b;", "Les/m0;", "binding", "<init>", "(Les/m0;)V", "item", "", "a", "(LEo/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Les/m0;", "getBinding", "()Les/m0;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AllMentionViewHolder implements d<Eo.b> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final C2265m0 binding;

    public AllMentionViewHolder(C2265m0 c2265m0) {
        Intrinsics.j(c2265m0, "binding");
        this.binding = c2265m0;
    }

    @SuppressLint({"SetTextI18n"})
    public void a(Eo.b item) {
        Intrinsics.j(item, "item");
        ProfileTextView profileTextView = this.binding.d;
        profileTextView.setText(profileTextView.getContext().getString(2132021093));
        this.binding.e.load(2131234222);
        ThemeView themeView = this.binding.c;
        Context context = themeView.getContext();
        Intrinsics.i(context, "getContext(...)");
        themeView.setBackground(m.a(context));
        C2265m0 c2265m0 = this.binding;
        c2265m0.b.setContentDescription(c2265m0.d.getText());
        P40.a aVar = P40.a.a;
        ConstraintLayout constraintLayout = this.binding.b;
        Intrinsics.i(constraintLayout, "container");
        P40.a.p(aVar, constraintLayout, (String) null, 2, (Object) null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AllMentionViewHolder) && Intrinsics.e(this.binding, ((AllMentionViewHolder) other).binding);
    }

    public int hashCode() {
        return this.binding.hashCode();
    }

    public String toString() {
        return "AllMentionViewHolder(binding=" + this.binding + ")";
    }
}
