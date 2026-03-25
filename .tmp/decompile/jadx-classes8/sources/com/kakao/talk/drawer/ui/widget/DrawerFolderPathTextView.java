package com.kakao.talk.drawer.ui.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: DrawerFolderPathTextView.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J1\u0010\u000f\u001a\u00020\u000e2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0003\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/kakao/talk/drawer/ui/widget/DrawerFolderPathTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "", "list", "prefixText", "", "lastTextStyle", "", "a", "(Ljava/util/List;Ljava/lang/String;I)V", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "C", "Ljava/util/List;", "cacheFolderPath", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class DrawerFolderPathTextView extends AppCompatTextView {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public List<String> cacheFolderPath;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DrawerFolderPathTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.j(context, "context");
        Intrinsics.j(attributeSet, "attrs");
        this.cacheFolderPath = new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void g(DrawerFolderPathTextView drawerFolderPathTextView, List list, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = drawerFolderPathTextView.getContext().getString(2132019219);
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        drawerFolderPathTextView.a(list, str, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(List<String> list, String prefixText, int lastTextStyle) {
        Intrinsics.j(prefixText, "prefixText");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(prefixText);
        if (list != null) {
            this.cacheFolderPath = list;
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                spannableStringBuilder.append((CharSequence) getContext().getString(2132019220, (String) it.next()));
            }
            if (getContext().getResources().getDisplayMetrics().widthPixels < ((int) getPaint().measureText(spannableStringBuilder.toString())) && list.size() > 1) {
                spannableStringBuilder.clear();
                spannableStringBuilder.append((CharSequence) getContext().getString(2132019219));
                spannableStringBuilder.append((CharSequence) getContext().getString(2132019221, CollectionsKt.last(list)));
            }
            int iD0 = StringsKt__StringsKt.D0(spannableStringBuilder, '>', 0, true, 2, (Object) null);
            if (iD0 != -1) {
                spannableStringBuilder.setSpan(new StyleSpan(lastTextStyle), iD0 + 1, spannableStringBuilder.length(), 33);
            }
        }
        super/*android.widget.TextView*/.setText(spannableStringBuilder);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onConfigurationChanged(Configuration newConfig) {
        super/*android.view.View*/.onConfigurationChanged(newConfig);
        g(this, this.cacheFolderPath, null, 0, 6, null);
    }
}
