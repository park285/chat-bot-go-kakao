package com.kakao.talk.core.ui.widget.dialog;

import S2.o;
import S2.p;
import W40.d;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.l;
import com.kakao.talk.core.ui.widget.ColorMode;
import com.kakao.talk.core.ui.widget.TdTextField;
import com.kakao.talk.core.ui.widget.dialog.TdDialogController;
import com.kakao.talk.core.ui.widget.dialog.b;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.AbstractC3242f;
import ry0.C3227E;
import ry0.EnumC3252p;
import ry0.InterfaceC3098d;
import ry0.InterfaceC3250n;
import ry0.M;
import ry0.N;
import ry0.O;
import ry0.d0;
import ry0.i;

/* JADX INFO: compiled from: TdDialog.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u001a\b\u0017\u0018\u0000 y2\u00020\u0001:\u0002z{B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\bJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010 \u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u0019¢\u0006\u0004\b \u0010!J\u0015\u0010$\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020&H\u0007¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020&H\u0007¢\u0006\u0004\b*\u0010)J\u000f\u0010+\u001a\u00020\u0006H\u0016¢\u0006\u0004\b+\u0010\u0003J\u0017\u0010.\u001a\u00020\u00062\b\u0010-\u001a\u0004\u0018\u00010,¢\u0006\u0004\b.\u0010/J\u0019\u00102\u001a\u0004\u0018\u0001012\u0006\u00100\u001a\u00020\u0019H\u0007¢\u0006\u0004\b2\u00103J\u001d\u00105\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u00104\u001a\u00020\u001b¢\u0006\u0004\b5\u0010\u001eJ\r\u00106\u001a\u00020\u0006¢\u0006\u0004\b6\u0010\u0003J\u0017\u00109\u001a\u00020\u00062\u0006\u00108\u001a\u000207H\u0016¢\u0006\u0004\b9\u0010:J\u0017\u0010;\u001a\u00020\u00062\u0006\u00108\u001a\u000207H\u0016¢\u0006\u0004\b;\u0010:J\r\u0010<\u001a\u00020\u0000¢\u0006\u0004\b<\u0010=J\u0015\u0010@\u001a\u00020\u00002\u0006\u0010?\u001a\u00020>¢\u0006\u0004\b@\u0010AJ\r\u0010B\u001a\u00020\u0006¢\u0006\u0004\bB\u0010\u0003J\u000f\u0010C\u001a\u00020\u0006H\u0007¢\u0006\u0004\bC\u0010\u0003R\"\u0010K\u001a\u00020D8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR$\u0010S\u001a\u0004\u0018\u00010L8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\"\u0010Z\u001a\u00020\u000f8\u0016@\u0016X\u0096.¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR$\u0010a\u001a\u0004\u0018\u00010&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R*\u0010j\u001a\u0004\u0018\u00010b8\u0016@\u0016X\u0097\u000e¢\u0006\u0018\n\u0004\bc\u0010d\u0012\u0004\bi\u0010\u0003\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\"\u0010m\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bk\u0010l\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR\"\u0010t\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bq\u0010l\u001a\u0004\br\u0010n\"\u0004\bs\u0010pR\u0011\u0010v\u001a\u00020\u001b8F¢\u0006\u0006\u001a\u0004\bu\u0010nR\u0011\u0010x\u001a\u00020\u001b8F¢\u0006\u0006\u001a\u0004\bw\u0010n¨\u0006|"}, d2 = {"Lcom/kakao/talk/core/ui/widget/dialog/b;", "Landroidx/fragment/app/l;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "witch", "", "enabled", "x3", "(IZ)V", "progress", "Z3", "(I)V", "", "text", "a4", "(Ljava/lang/String;)V", "Landroid/content/Context;", "context", "B3", "(Landroid/content/Context;)Landroid/app/Dialog;", "A3", "dismiss", "Landroid/content/DialogInterface$OnDismissListener;", "onDismissListener", "T3", "(Landroid/content/DialogInterface$OnDismissListener;)V", "whichButton", "Landroid/widget/Button;", "C3", "(I)Landroid/widget/Button;", "isEnabled", "N3", "y3", "Landroid/content/DialogInterface;", "dialog", "onCancel", "(Landroid/content/DialogInterface;)V", "onDismiss", "X3", "()Lcom/kakao/talk/core/ui/widget/dialog/b;", "Landroidx/fragment/app/FragmentManager;", "manager", "Y3", "(Landroidx/fragment/app/FragmentManager;)Lcom/kakao/talk/core/ui/widget/dialog/b;", "L3", "W3", "Lcom/kakao/talk/core/ui/widget/dialog/TdDialogController;", "C", "Lcom/kakao/talk/core/ui/widget/dialog/TdDialogController;", "D3", "()Lcom/kakao/talk/core/ui/widget/dialog/TdDialogController;", "O3", "(Lcom/kakao/talk/core/ui/widget/dialog/TdDialogController;)V", "controller", "Landroid/view/Window;", "D", "Landroid/view/Window;", "H3", "()Landroid/view/Window;", "V3", "(Landroid/view/Window;)V", "window", "E", "Landroid/app/Dialog;", "F3", "()Landroid/app/Dialog;", "S3", "(Landroid/app/Dialog;)V", "mDialog", "F", "Landroid/content/Context;", "E3", "()Landroid/content/Context;", "Q3", "(Landroid/content/Context;)V", "mContext", "Lcom/kakao/talk/core/ui/widget/dialog/TdDialogController$Params;", "G", "Lcom/kakao/talk/core/ui/widget/dialog/TdDialogController$Params;", "G3", "()Lcom/kakao/talk/core/ui/widget/dialog/TdDialogController$Params;", "U3", "(Lcom/kakao/talk/core/ui/widget/dialog/TdDialogController$Params;)V", "getParams$annotations", "params", "H", "Z", "isDismissOnButtonClicked", "()Z", "P3", "(Z)V", "I", "getAllowRecreate", "M3", "allowRecreate", "J3", "isShowing", "I3", "isForceCancelable", "J", "a", "b", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class b extends l {

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int K = 8;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public TdDialogController controller;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public Window window;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public Dialog mDialog;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public Context mContext;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public TdDialogController.Params params;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public boolean isDismissOnButtonClicked = true;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    public boolean allowRecreate = true;

    /* JADX INFO: compiled from: TdDialog.kt */
    @Metadata(d1 = {"\u0000Ì\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\b\u0017\u0018\u0000 \u009f\u00012\u00020\u0001:\u0002\u008e\u0001B\u001d\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0017\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\tJ\u0019\u0010\f\u001a\u00020\u00002\b\b\u0001\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00002\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00002\b\b\u0001\u0010\u001c\u001a\u00020\n¢\u0006\u0004\b\u001d\u0010\rJ\u0017\u0010\u001f\u001a\u00020\u00002\b\u0010\u001e\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u001f\u0010\u0011J7\u0010%\u001a\u00020\u00002\b\b\u0001\u0010 \u001a\u00020\n2\u001e\b\u0002\u0010$\u001a\u0018\u0012\u0004\u0012\u00020\"\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020#\u0018\u00010!¢\u0006\u0004\b%\u0010&J5\u0010)\u001a\u00020\u00002\u0006\u0010(\u001a\u00020'2\u001e\b\u0002\u0010$\u001a\u0018\u0012\u0004\u0012\u00020\"\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020#\u0018\u00010!¢\u0006\u0004\b)\u0010*J7\u0010+\u001a\u00020\u00002\b\b\u0001\u0010 \u001a\u00020\n2\u001e\b\u0002\u0010$\u001a\u0018\u0012\u0004\u0012\u00020\"\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020#\u0018\u00010!¢\u0006\u0004\b+\u0010&J9\u0010,\u001a\u00020\u00002\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'2\u001e\b\u0002\u0010$\u001a\u0018\u0012\u0004\u0012\u00020\"\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020#\u0018\u00010!¢\u0006\u0004\b,\u0010*J7\u0010-\u001a\u00020\u00002\b\b\u0001\u0010 \u001a\u00020\n2\u001e\b\u0002\u0010$\u001a\u0018\u0012\u0004\u0012\u00020\"\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020#\u0018\u00010!¢\u0006\u0004\b-\u0010&J\u001d\u00100\u001a\u00020\u00002\u0006\u0010.\u001a\u00020\n2\u0006\u0010/\u001a\u00020\u0014¢\u0006\u0004\b0\u00101J\u0015\u00103\u001a\u00020\u00002\u0006\u00102\u001a\u00020\u0014¢\u0006\u0004\b3\u0010\u0017J\u0017\u00106\u001a\u00020\u00002\b\u00105\u001a\u0004\u0018\u000104¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u00020\u00002\b\u00105\u001a\u0004\u0018\u000108¢\u0006\u0004\b9\u0010:J\u0017\u0010<\u001a\u00020\u00002\u0006\u0010;\u001a\u00020\u0014H\u0016¢\u0006\u0004\b<\u0010\u0017J\u0019\u0010>\u001a\u00020\u00002\n\b\u0002\u00105\u001a\u0004\u0018\u00010=¢\u0006\u0004\b>\u0010?J!\u0010B\u001a\u00020\u00002\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020#0@¢\u0006\u0004\bB\u0010CJ\u0015\u0010E\u001a\u00020\u00002\u0006\u0010D\u001a\u00020\u0014¢\u0006\u0004\bE\u0010\u0017J\u0017\u0010G\u001a\u00020\u00002\u0006\u0010F\u001a\u00020\nH\u0016¢\u0006\u0004\bG\u0010\rJ\u0019\u0010I\u001a\u00020\u00002\b\u0010H\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\bI\u0010\u0011J\u001f\u0010K\u001a\u00020\u00002\u0006\u0010F\u001a\u00020\n2\b\b\u0002\u0010J\u001a\u00020\u0014¢\u0006\u0004\bK\u00101J!\u0010M\u001a\u00020\u00002\u0012\u0010L\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020#0@¢\u0006\u0004\bM\u0010CJ\u0015\u0010O\u001a\u00020\u00002\u0006\u0010N\u001a\u00020\u0014¢\u0006\u0004\bO\u0010\u0017J\u0019\u0010R\u001a\u00020\u00002\b\u0010Q\u001a\u0004\u0018\u00010PH\u0007¢\u0006\u0004\bR\u0010SJ+\u0010V\u001a\u00020\u00002\u0006\u0010U\u001a\u00020T2\u0014\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020#\u0018\u00010@¢\u0006\u0004\bV\u0010WJ\u0015\u0010Y\u001a\u00020\u00002\u0006\u0010X\u001a\u00020\u0018¢\u0006\u0004\bY\u0010\u001bJ\u0015\u0010[\u001a\u00020\u00002\u0006\u0010Z\u001a\u00020\u0014¢\u0006\u0004\b[\u0010\u0017J@\u0010_\u001a\u00020\u00002\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182%\b\u0002\u0010^\u001a\u001f\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\\\u0012\b\b]\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020#\u0018\u00010@H\u0016¢\u0006\u0004\b_\u0010`J:\u0010a\u001a\u00020\u00002\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182!\u0010^\u001a\u001d\u0012\u0013\u0012\u00110\u0018¢\u0006\f\b\\\u0012\b\b]\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020#0@¢\u0006\u0004\ba\u0010`J\u0015\u0010b\u001a\u00020\u00002\u0006\u0010H\u001a\u00020'¢\u0006\u0004\bb\u0010cJ-\u0010h\u001a\u00020\u00002\u001e\u0010g\u001a\u001a\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020e\u0012\u0004\u0012\u00020f\u0012\u0004\u0012\u00020#0d¢\u0006\u0004\bh\u0010iJ\u0015\u0010k\u001a\u00020\u00002\u0006\u0010j\u001a\u00020\u0014¢\u0006\u0004\bk\u0010\u0017J-\u0010o\u001a\u00020\u00002\b\b\u0002\u0010l\u001a\u00020\n2\b\b\u0002\u0010m\u001a\u00020\n2\n\b\u0002\u0010n\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\bo\u0010pJ\u0015\u0010q\u001a\u00020\u00002\u0006\u0010(\u001a\u00020'¢\u0006\u0004\bq\u0010cJ\u0015\u0010s\u001a\u00020\u00002\u0006\u0010r\u001a\u00020\u0014¢\u0006\u0004\bs\u0010\u0017J\u0015\u0010u\u001a\u00020\u00002\u0006\u0010t\u001a\u00020\u0014¢\u0006\u0004\bu\u0010\u0017J\u0015\u0010v\u001a\u00020\u00002\u0006\u0010r\u001a\u00020\u0014¢\u0006\u0004\bv\u0010\u0017JB\u0010\u007f\u001a\u00020\u00002\f\u0010y\u001a\b\u0012\u0004\u0012\u00020x0w2\b\b\u0002\u0010z\u001a\u00020\n2\u0010\b\u0002\u0010|\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140{2\b\b\u0002\u0010~\u001a\u00020}¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u0013\u0010\u0082\u0001\u001a\u00030\u0081\u0001H\u0016¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u0012\u0010\u0084\u0001\u001a\u00020#H\u0016¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u001f\u0010\u0087\u0001\u001a\u00020#2\u000b\b\u0002\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J\u001a\u0010\u008a\u0001\u001a\u00020\u00002\u0007\u0010\u0089\u0001\u001a\u00020\nH\u0007¢\u0006\u0005\b\u008a\u0001\u0010\rJ%\u0010\u008d\u0001\u001a\u00020\u00002\u0014\u0010\u008c\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u008b\u0001\u0012\u0004\u0012\u00020#0@¢\u0006\u0005\b\u008d\u0001\u0010CR'\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u008e\u0001\u0010\u008f\u0001\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001\"\u0005\b\u0092\u0001\u0010\tR\u001d\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\u0010\n\u0006\b\u0093\u0001\u0010\u0094\u0001\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001R*\u0010\u009e\u0001\u001a\u00030\u0097\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0098\u0001\u0010\u0099\u0001\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001\"\u0006\b\u009c\u0001\u0010\u009d\u0001¨\u0006 \u0001"}, d2 = {"Lcom/kakao/talk/core/ui/widget/dialog/b$a;", "", "Landroid/content/Context;", "mContext", "Lcom/kakao/talk/core/ui/widget/ColorMode;", "colorMode", "<init>", "(Landroid/content/Context;Lcom/kakao/talk/core/ui/widget/ColorMode;)V", "context", "(Landroid/content/Context;)V", "", "titleId", "e0", "(I)Lcom/kakao/talk/core/ui/widget/dialog/b$a;", "", "title", "f0", "(Ljava/lang/CharSequence;)Lcom/kakao/talk/core/ui/widget/dialog/b$a;", "i0", "()Lcom/kakao/talk/core/ui/widget/dialog/b$a;", "", "titleA11yFocusOnInit", "g0", "(Z)Lcom/kakao/talk/core/ui/widget/dialog/b$a;", "Landroid/view/View;", "view", "h0", "(Landroid/view/View;)Lcom/kakao/talk/core/ui/widget/dialog/b$a;", "subtitleId", "b0", "subtitle", "c0", "resId", "Lkotlin/Function2;", "Landroid/app/Dialog;", "", "onClickListener", "S", "(ILkotlin/jvm/functions/Function2;)Lcom/kakao/talk/core/ui/widget/dialog/b$a;", "", "text", "T", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;)Lcom/kakao/talk/core/ui/widget/dialog/b$a;", "G", "H", "K", "witch", "enabled", "m", "(IZ)Lcom/kakao/talk/core/ui/widget/dialog/b$a;", "isVertical", "n", "Lsr/n;", "listener", "P", "(Lsr/n;)Lcom/kakao/talk/core/ui/widget/dialog/b$a;", "Landroid/content/DialogInterface$OnDismissListener;", "O", "(Landroid/content/DialogInterface$OnDismissListener;)Lcom/kakao/talk/core/ui/widget/dialog/b$a;", "cancelable", "o", "Landroid/content/DialogInterface$OnCancelListener;", "M", "(Landroid/content/DialogInterface$OnCancelListener;)Lcom/kakao/talk/core/ui/widget/dialog/b$a;", "Lkotlin/Function1;", "Lcom/kakao/talk/core/ui/widget/dialog/TdDialogController$c;", "x", "(Lkotlin/jvm/functions/Function1;)Lcom/kakao/talk/core/ui/widget/dialog/b$a;", "isDismissOnButtonClicked", "v", "messageId", "E", "message", "F", "forAgree", "q", "onCheckChanged", "N", "isChecked", "p", "Landroid/graphics/drawable/Drawable;", "bgDrawable", "l", "(Landroid/graphics/drawable/Drawable;)Lcom/kakao/talk/core/ui/widget/dialog/b$a;", "Lsr/E;", "listAdapter", "k", "(Lsr/E;Lkotlin/jvm/functions/Function1;)Lcom/kakao/talk/core/ui/widget/dialog/b$a;", "titleView", "j0", "isScrollVertical", "R", "Lkotlin/ParameterName;", "name", "onViewInflated", "s", "(Landroid/view/View;Lkotlin/jvm/functions/Function1;)Lcom/kakao/talk/core/ui/widget/dialog/b$a;", "u", "a0", "(Ljava/lang/String;)Lcom/kakao/talk/core/ui/widget/dialog/b$a;", "Lkotlin/Function3;", "Lcom/kakao/talk/core/ui/widget/TdTextField;", "Lcom/kakao/talk/core/ui/widget/dialog/TdDialogController;", "onInflated", "Q", "(Lkotlin/jvm/functions/Function3;)Lcom/kakao/talk/core/ui/widget/dialog/b$a;", "isVisible", "d0", "initial", "max", "isIndeterminate", "W", "(IILjava/lang/Boolean;)Lcom/kakao/talk/core/ui/widget/dialog/b$a;", "Y", "value", "w", "forceCancelable", "y", "Z", "", "Lsr/f;", "items", "selected", "Lkotlin/Function0;", "clickable", "Lsr/p;", "selectionType", "z", "(Ljava/util/List;ILkotlin/jvm/functions/Function0;Lsr/p;)Lcom/kakao/talk/core/ui/widget/dialog/b$a;", "Lcom/kakao/talk/core/ui/widget/dialog/b;", "e", "()Lcom/kakao/talk/core/ui/widget/dialog/b;", "k0", "()V", "allowRecreate", "l0", "(Ljava/lang/Boolean;)V", "maxWidth", "D", "Landroid/widget/TextView;", "customizer", "i", "a", "Landroid/content/Context;", "g", "()Landroid/content/Context;", "setMContext", "b", "Lcom/kakao/talk/core/ui/widget/ColorMode;", "getColorMode", "()Lcom/kakao/talk/core/ui/widget/ColorMode;", "Lcom/kakao/talk/core/ui/widget/dialog/TdDialogController$Params;", "c", "Lcom/kakao/talk/core/ui/widget/dialog/TdDialogController$Params;", "h", "()Lcom/kakao/talk/core/ui/widget/dialog/TdDialogController$Params;", "setParams", "(Lcom/kakao/talk/core/ui/widget/dialog/TdDialogController$Params;)V", "params", "d", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static class a {

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int e = 8;

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public Context mContext;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final ColorMode colorMode;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public TdDialogController.Params params;

        /* JADX INFO: renamed from: com.kakao.talk.core.ui.widget.dialog.b$a$a, reason: collision with other inner class name and from kotlin metadata */
        /* JADX INFO: compiled from: TdDialog.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0086\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/kakao/talk/core/ui/widget/dialog/b$a$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/kakao/talk/core/ui/widget/ColorMode;", "colorMode", "Lcom/kakao/talk/core/ui/widget/dialog/b$a;", "a", "(Landroid/content/Context;Lcom/kakao/talk/core/ui/widget/ColorMode;)Lcom/kakao/talk/core/ui/widget/dialog/b$a;", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final a a(Context context, ColorMode colorMode) {
                Intrinsics.j(context, "context");
                return new a(context, colorMode, null);
            }

            public Companion() {
            }
        }

        /* JADX INFO: renamed from: com.kakao.talk.core.ui.widget.dialog.b$a$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TdDialog.kt */
        @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J+\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/kakao/talk/core/ui/widget/dialog/b$a$b", "Landroid/content/DialogInterface$OnKeyListener;", "Landroid/content/DialogInterface;", "dialog", "", "keyCode", "Landroid/view/KeyEvent;", "event", "", "onKey", "(Landroid/content/DialogInterface;ILandroid/view/KeyEvent;)Z", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class DialogInterfaceOnKeyListenerC0289b implements DialogInterface.OnKeyListener {
            public final /* synthetic */ b C;

            public DialogInterfaceOnKeyListenerC0289b(b bVar) {
                this.C = bVar;
            }

            @Override // android.content.DialogInterface.OnKeyListener
            public boolean onKey(DialogInterface dialog, int keyCode, KeyEvent event) {
                Function1<TdDialogController.c, Unit> function1I;
                if (keyCode != 4) {
                    return false;
                }
                TdDialogController.Params params = this.C.getParams();
                if (params != null && (function1I = params.i()) != null) {
                    function1I.invoke(TdDialogController.c.Keypad);
                }
                if (dialog == null) {
                    return true;
                }
                dialog.dismiss();
                return true;
            }
        }

        /* JADX INFO: compiled from: TdDialog.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakao.talk.core.ui.widget.dialog.TdDialog$Builder$show$1", f = "TdDialog.kt", l = {}, m = "invokeSuspend")
        @SourceDebugExtension
        public static final class c extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ Boolean E;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(Boolean bool, Continuation<? super c> continuation) {
                super(2, continuation);
                this.E = bool;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return a.this.new c(this.E, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                rx0.a.f();
                if (this.C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                try {
                    b bVarX3 = a.this.e().X3();
                    Boolean bool = this.E;
                    if (bool != null) {
                        bVarX3.M3(bool.booleanValue());
                    }
                } catch (Exception unused) {
                }
                return Unit.a;
            }

            public final Object invoke(M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        public /* synthetic */ a(Context context, ColorMode colorMode, DefaultConstructorMarker defaultConstructorMarker) {
            this(context, colorMode);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ a A(a aVar, List list, int i, Function0 function0, EnumC3252p enumC3252p, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setItems");
            }
            if ((i2 & 2) != 0) {
                i = -1;
            }
            if ((i2 & 4) != 0) {
                function0 = new Function0() { // from class: sr.q
                    public final Object invoke() {
                        return Boolean.valueOf(b.a.B());
                    }
                };
            }
            if ((i2 & 8) != 0) {
                enumC3252p = EnumC3252p.None;
            }
            return aVar.z(list, i, function0, enumC3252p);
        }

        public static final boolean B() {
            return true;
        }

        public static final Unit C(Function0 function0, C3227E c3227e, int i) {
            if (Intrinsics.e(function0.invoke(), Boolean.TRUE)) {
                AbstractC3242f abstractC3242fU = c3227e.u(i);
                c3227e.B(i);
                abstractC3242fU.performClick();
            }
            return Unit.a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ a I(a aVar, int i, Function2 function2, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setNegativeButton");
            }
            if ((i2 & 2) != 0) {
                function2 = null;
            }
            return aVar.G(i, function2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ a J(a aVar, String str, Function2 function2, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setNegativeButton");
            }
            if ((i & 1) != 0) {
                str = null;
            }
            if ((i & 2) != 0) {
                function2 = null;
            }
            return aVar.H(str, function2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ a L(a aVar, int i, Function2 function2, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setNeutralButton");
            }
            if ((i2 & 2) != 0) {
                function2 = null;
            }
            return aVar.K(i, function2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ a U(a aVar, int i, Function2 function2, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setPositiveButton");
            }
            if ((i2 & 2) != 0) {
                function2 = null;
            }
            return aVar.S(i, function2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ a V(a aVar, String str, Function2 function2, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setPositiveButton");
            }
            if ((i & 2) != 0) {
                function2 = null;
            }
            return aVar.T(str, function2);
        }

        public static /* synthetic */ a X(a aVar, int i, int i2, Boolean bool, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setProgressInitialize");
            }
            if ((i3 & 1) != 0) {
                i = 0;
            }
            if ((i3 & 2) != 0) {
                i2 = 100;
            }
            if ((i3 & 4) != 0) {
                bool = null;
            }
            return aVar.W(i, i2, bool);
        }

        public static final void f(b bVar, DialogInterface dialogInterface) {
            Function1<TdDialogController.c, Unit> function1I;
            TdDialogController.Params params = bVar.getParams();
            if (params == null || (function1I = params.i()) == null) {
                return;
            }
            function1I.invoke(TdDialogController.c.OutsideTouched);
        }

        public static final void j(Function1 function1, TextView textView) {
            Intrinsics.j(textView, "it");
            function1.invoke(textView);
        }

        public static /* synthetic */ a r(a aVar, int i, boolean z, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setCheckBoxMessage");
            }
            if ((i2 & 2) != 0) {
                z = false;
            }
            return aVar.q(i, z);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ a t(a aVar, View view, Function1 function1, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setContentView");
            }
            if ((i & 2) != 0) {
                function1 = null;
            }
            return aVar.s(view, function1);
        }

        @Deprecated
        public final a D(int maxWidth) {
            this.params.W(maxWidth);
            return this;
        }

        public a E(int messageId) {
            this.params.X(this.mContext.getText(messageId));
            return this;
        }

        public a F(CharSequence message) {
            this.params.X(message);
            return this;
        }

        public final a G(int resId, Function2<? super Dialog, Object, Unit> onClickListener) {
            this.params.l(this.mContext.getString(resId));
            this.params.a0(onClickListener);
            return this;
        }

        public final a H(String text, Function2<? super Dialog, Object, Unit> onClickListener) {
            TdDialogController.Params params = this.params;
            if (text == null) {
                text = this.mContext.getString(o.b);
                Intrinsics.i(text, "getString(...)");
            }
            params.l(text);
            this.params.a0(onClickListener);
            return this;
        }

        public final a K(int resId, Function2<? super Dialog, Object, Unit> onClickListener) {
            this.params.m(this.mContext.getString(resId));
            this.params.b0(onClickListener);
            return this;
        }

        public final a M(DialogInterface.OnCancelListener listener) {
            this.params.v(listener);
            return this;
        }

        public final a N(Function1<? super Boolean, Unit> onCheckChanged) {
            Intrinsics.j(onCheckChanged, "onCheckChanged");
            this.params.f0(onCheckChanged);
            return this;
        }

        public final a O(DialogInterface.OnDismissListener listener) {
            this.params.T(listener);
            return this;
        }

        public final a P(InterfaceC3250n listener) {
            this.params.s0(listener);
            return this;
        }

        public final a Q(Function3<? super Dialog, ? super TdTextField, ? super TdDialogController, Unit> onInflated) {
            Intrinsics.j(onInflated, "onInflated");
            this.params.i0(onInflated);
            return this;
        }

        public final a R(boolean isScrollVertical) {
            this.params.p0(isScrollVertical);
            return this;
        }

        public final a S(int resId, Function2<? super Dialog, Object, Unit> onClickListener) {
            this.params.q(this.mContext.getString(resId));
            this.params.k0(onClickListener);
            return this;
        }

        public final a T(String text, Function2<? super Dialog, Object, Unit> onClickListener) {
            Intrinsics.j(text, "text");
            this.params.q(text);
            this.params.k0(onClickListener);
            return this;
        }

        public final a W(int initial, int max, Boolean isIndeterminate) {
            this.params.M(initial);
            this.params.V(max);
            this.params.l0(isIndeterminate);
            return this;
        }

        public final a Y(String text) {
            Intrinsics.j(text, "text");
            this.params.o0(text);
            return this;
        }

        public final a Z(boolean value) {
            this.params.q0(value);
            return this;
        }

        public final a a0(String message) {
            Intrinsics.j(message, "message");
            if (message.length() == 0) {
                return this;
            }
            this.params.v0(message);
            return this;
        }

        public final a b0(int subtitleId) {
            this.params.w0(this.mContext.getText(subtitleId));
            return this;
        }

        public final a c0(CharSequence subtitle) {
            this.params.w0(subtitle);
            return this;
        }

        public final a d0(boolean isVisible) {
            this.params.x0(isVisible);
            return this;
        }

        public b e() {
            final b bVarB = b.INSTANCE.b(this.mContext, this.params);
            Dialog dialog = bVarB.getDialog();
            if (dialog != null) {
                dialog.setOnKeyListener(new DialogInterfaceOnKeyListenerC0289b(bVarB));
            }
            Dialog dialog2 = bVarB.getDialog();
            if (dialog2 != null) {
                dialog2.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: sr.r
                    @Override // android.content.DialogInterface.OnCancelListener
                    public final void onCancel(DialogInterface dialogInterface) {
                        b.a.f(bVarB, dialogInterface);
                    }
                });
            }
            return bVarB;
        }

        public a e0(int titleId) {
            this.params.z0(this.mContext.getText(titleId));
            return this;
        }

        public a f0(CharSequence title) {
            this.params.z0(title);
            return this;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final Context getMContext() {
            return this.mContext;
        }

        public final a g0(boolean titleA11yFocusOnInit) {
            this.params.A0(titleA11yFocusOnInit);
            return this;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final TdDialogController.Params getParams() {
            return this.params;
        }

        public final a h0(View view) {
            Intrinsics.j(view, "view");
            this.params.B0(view);
            return this;
        }

        public final a i(final Function1<? super TextView, Unit> customizer) {
            Intrinsics.j(customizer, "customizer");
            this.params.Z(new InterfaceC3098d() { // from class: sr.t
                @Override // ry0.InterfaceC3098d
                public final void a(TextView textView) {
                    b.a.j(customizer, textView);
                }
            });
            return this;
        }

        public a i0() {
            this.params.C0(true);
            return this;
        }

        public final a j0(View titleView) {
            Intrinsics.j(titleView, "titleView");
            this.params.D0(titleView);
            return this;
        }

        public final a k(C3227E listAdapter, Function1<? super Integer, Unit> onClickListener) {
            Intrinsics.j(listAdapter, "listAdapter");
            this.params.P(listAdapter);
            this.params.S(onClickListener);
            return this;
        }

        public void k0() {
            l0(null);
        }

        @Deprecated
        public final a l(Drawable bgDrawable) {
            this.params.j(bgDrawable);
            return this;
        }

        public void l0(Boolean allowRecreate) {
            i.d(N.a(Intrinsics.e(Thread.currentThread(), Looper.getMainLooper().getThread()) ? d0.c().m0() : d0.c()), (CoroutineContext) null, (O) null, new c(allowRecreate, null), 3, (Object) null);
        }

        public final a m(int witch, boolean enabled) {
            this.params.k(new Pair<>(Integer.valueOf(witch), Boolean.valueOf(enabled)));
            return this;
        }

        public final a n(boolean isVertical) {
            this.params.u(isVertical);
            return this;
        }

        public a o(boolean cancelable) {
            this.params.w(cancelable);
            return this;
        }

        public final a p(boolean isChecked) {
            this.params.x(isChecked);
            return this;
        }

        public final a q(int messageId, boolean forAgree) {
            this.params.A(this.mContext.getString(messageId));
            this.params.z(forAgree);
            return this;
        }

        public a s(View view, Function1<? super View, Unit> onViewInflated) {
            this.params.G(view);
            this.params.j0(onViewInflated);
            return this;
        }

        public final a u(View view, Function1<? super View, Unit> onViewInflated) {
            Intrinsics.j(onViewInflated, "onViewInflated");
            this.params.H(view);
            this.params.j0(onViewInflated);
            return this;
        }

        public final a v(boolean isDismissOnButtonClicked) {
            this.params.J(isDismissOnButtonClicked);
            return this;
        }

        public final a w(boolean value) {
            this.params.K(value);
            return this;
        }

        public final a x(Function1<? super TdDialogController.c, Unit> listener) {
            Intrinsics.j(listener, "listener");
            this.params.d0(listener);
            return this;
        }

        public final a y(boolean forceCancelable) {
            this.params.L(forceCancelable);
            return this;
        }

        public final a z(List<? extends AbstractC3242f> items, int selected, final Function0<Boolean> clickable, EnumC3252p selectionType) {
            Intrinsics.j(items, "items");
            Intrinsics.j(clickable, "clickable");
            Intrinsics.j(selectionType, "selectionType");
            final C3227E c3227e = new C3227E(this.mContext, items, selectionType, this.params.getColorMode());
            c3227e.A(selected);
            k(c3227e, new Function1() { // from class: sr.s
                public final Object invoke(Object obj) {
                    return b.a.C(clickable, c3227e, ((Integer) obj).intValue());
                }
            });
            return this;
        }

        public a(Context context, ColorMode colorMode) {
            this.mContext = context;
            this.colorMode = colorMode;
            this.params = new TdDialogController.Params();
            TypedArray typedArrayObtainStyledAttributes = this.mContext.getTheme().obtainStyledAttributes(new int[]{S2.i.b});
            int i = typedArrayObtainStyledAttributes.getInt(0, ColorMode.DayNight.ordinal());
            typedArrayObtainStyledAttributes.recycle();
            this.params.D(ColorMode.INSTANCE.a(i));
            if (colorMode != null) {
                this.params.D(colorMode);
            }
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        @Deprecated
        public a(Context context) {
            this(context, ColorMode.DayNight);
            Intrinsics.j(context, "context");
        }
    }

    /* JADX INFO: renamed from: com.kakao.talk.core.ui.widget.dialog.b$b, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: TdDialog.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00108\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/kakao/talk/core/ui/widget/dialog/b$b;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/kakao/talk/core/ui/widget/ColorMode;", "colorMode", "Lcom/kakao/talk/core/ui/widget/dialog/b$a;", "c", "(Landroid/content/Context;Lcom/kakao/talk/core/ui/widget/ColorMode;)Lcom/kakao/talk/core/ui/widget/dialog/b$a;", "Lcom/kakao/talk/core/ui/widget/dialog/TdDialogController$Params;", "params", "Lcom/kakao/talk/core/ui/widget/dialog/b;", "b", "(Landroid/content/Context;Lcom/kakao/talk/core/ui/widget/dialog/TdDialogController$Params;)Lcom/kakao/talk/core/ui/widget/dialog/b;", "", "STATE_KEY_ALLOW_RECREATE", "Ljava/lang/String;", "STATE_KEY_PARAMS", "TAG", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ a d(Companion companion, Context context, ColorMode colorMode, int i, Object obj) {
            if ((i & 2) != 0) {
                colorMode = null;
            }
            return companion.c(context, colorMode);
        }

        public final b b(Context context, TdDialogController.Params params) {
            b bVar = new b();
            bVar.Q3(context);
            bVar.U3(params);
            return bVar;
        }

        public final a c(Context context, ColorMode colorMode) {
            Intrinsics.j(context, "context");
            return a.INSTANCE.a(context, colorMode);
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: TdDialog.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"com/kakao/talk/core/ui/widget/dialog/b$c", "Landroid/app/Dialog;", "Landroid/view/MotionEvent;", "event", "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "", "onBackPressed", "()V", "a", "()Z", "isCancelable", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c extends Dialog {
        public final /* synthetic */ Context C;
        public final /* synthetic */ b D;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context, b bVar, int i) {
            super(context, i);
            this.C = context;
            this.D = bVar;
        }

        public final boolean a() {
            Activity activityD = d.d(this.C);
            return (activityD == null || activityD.isFinishing()) ? false : true;
        }

        @Override // android.app.Dialog
        public void onBackPressed() {
            if (this.D.D3().getCancelable() && a()) {
                super.onBackPressed();
            }
        }

        @Override // android.app.Dialog
        public boolean onTouchEvent(MotionEvent event) {
            Intrinsics.j(event, "event");
            if (event.getAction() != 1 || !this.D.D3().getCancelable() || !a()) {
                return false;
            }
            cancel();
            return false;
        }
    }

    public final Dialog A3(Context context) {
        Intrinsics.j(context, "context");
        return new c(context, this, p.s0);
    }

    public final Dialog B3(Context context) {
        Intrinsics.j(context, "context");
        Dialog dialogA3 = A3(context);
        V3(dialogA3.getWindow());
        O3(new TdDialogController(context, dialogA3, getWindow()));
        return dialogA3;
    }

    @Deprecated
    public final Button C3(int whichButton) {
        if (this.controller != null) {
            return D3().U(whichButton);
        }
        throw new IllegalStateException("controller was not initialized.");
    }

    public TdDialogController D3() {
        TdDialogController tdDialogController = this.controller;
        if (tdDialogController != null) {
            return tdDialogController;
        }
        Intrinsics.B("controller");
        return null;
    }

    /* JADX INFO: renamed from: E3, reason: from getter */
    public final Context getMContext() {
        return this.mContext;
    }

    public Dialog F3() {
        Dialog dialog = this.mDialog;
        if (dialog != null) {
            return dialog;
        }
        Intrinsics.B("mDialog");
        return null;
    }

    /* JADX INFO: renamed from: G3, reason: from getter */
    public TdDialogController.Params getParams() {
        return this.params;
    }

    /* JADX INFO: renamed from: H3, reason: from getter */
    public Window getWindow() {
        return this.window;
    }

    public final boolean I3() {
        if (this.controller != null) {
            return D3().getIsForceCancelable();
        }
        return false;
    }

    public final boolean J3() {
        Dialog dialog = getDialog();
        if (dialog != null) {
            return dialog.isShowing();
        }
        return false;
    }

    public final void L3() {
        androidx.fragment.app.O oS = getParentFragmentManager().s();
        oS.t(this);
        oS.k();
    }

    public final void M3(boolean z) {
        this.allowRecreate = z;
    }

    public final void N3(int witch, boolean isEnabled) {
        if (this.controller == null) {
            throw new IllegalStateException("controller was not initialized.");
        }
        D3().s0(witch, isEnabled);
    }

    public void O3(TdDialogController tdDialogController) {
        Intrinsics.j(tdDialogController, "<set-?>");
        this.controller = tdDialogController;
    }

    public final void P3(boolean z) {
        this.isDismissOnButtonClicked = z;
    }

    public final void Q3(Context context) {
        this.mContext = context;
    }

    public void S3(Dialog dialog) {
        Intrinsics.j(dialog, "<set-?>");
        this.mDialog = dialog;
    }

    public final void T3(DialogInterface.OnDismissListener onDismissListener) {
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnDismissListener(onDismissListener);
        }
    }

    public void U3(TdDialogController.Params params) {
        this.params = params;
    }

    public void V3(Window window) {
        this.window = window;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void W3() throws NoWhenBranchMatchedException {
        TdDialogController.Params params = getParams();
        if (params != null) {
            params.a(D3());
        }
        D3().W0();
    }

    public final b X3() {
        try {
            Context context = this.mContext;
            Activity activityD = context != null ? d.d(context) : null;
            Intrinsics.h(activityD, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            show(((AppCompatActivity) activityD).getSupportFragmentManager(), "TdDialog");
            return this;
        } catch (Exception e) {
            String.valueOf(e);
            return this;
        }
    }

    public final b Y3(FragmentManager manager) {
        Intrinsics.j(manager, "manager");
        try {
            show(manager, "TdDialog");
            return this;
        } catch (Exception e) {
            String.valueOf(e);
            return this;
        }
    }

    public final void Z3(int progress) {
        TdDialogController.b1(D3(), progress, false, 2, null);
    }

    public final void a4(String text) {
        Intrinsics.j(text, "text");
        D3().c1(text);
    }

    public void dismiss() {
        try {
            Dialog dialog = getDialog();
            if (dialog != null) {
                dialog.dismiss();
            }
        } catch (Exception e) {
            String.valueOf(e);
        }
    }

    public void onCancel(DialogInterface dialog) {
        DialogInterface.OnCancelListener cancelListener;
        Intrinsics.j(dialog, "dialog");
        TdDialogController.Params params = getParams();
        if (params == null || (cancelListener = params.getCancelListener()) == null) {
            return;
        }
        cancelListener.onCancel(dialog);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onConfigurationChanged(Configuration newConfig) throws NoWhenBranchMatchedException {
        Intrinsics.j(newConfig, "newConfig");
        super/*androidx.fragment.app.Fragment*/.onConfigurationChanged(newConfig);
        D3().j0();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onCreate(Bundle savedInstanceState) throws NoWhenBranchMatchedException {
        super.onCreate(savedInstanceState);
        if (savedInstanceState != null) {
            boolean z = savedInstanceState.getBoolean("allow_recreate", true);
            this.allowRecreate = z;
            if (!z) {
                L3();
                return;
            } else {
                U3((TdDialogController.Params) N2.b.a(savedInstanceState, "params", TdDialogController.Params.class));
                if (getParams() == null) {
                    L3();
                }
            }
        }
        Context contextRequireContext = requireContext();
        Intrinsics.i(contextRequireContext, "requireContext(...)");
        S3(A3(contextRequireContext));
        Context contextRequireContext2 = this.mContext;
        if (contextRequireContext2 == null) {
            contextRequireContext2 = requireContext();
            Intrinsics.i(contextRequireContext2, "requireContext(...)");
        }
        V3(F3().getWindow());
        O3(new TdDialogController(contextRequireContext2, F3(), getWindow()));
        TdDialogController.Params params = getParams();
        if (params != null) {
            params.a(D3());
        }
        D3().W0();
    }

    public Dialog onCreateDialog(Bundle savedInstanceState) {
        return F3();
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Window window;
        Intrinsics.j(inflater, "inflater");
        InterfaceC3250n onShowListener = D3().getOnShowListener();
        if (onShowListener != null) {
            onShowListener.a();
        }
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.clearFlags(131080);
        }
        D3().Y0();
        return super/*androidx.fragment.app.Fragment*/.onCreateView(inflater, container, savedInstanceState);
    }

    public void onDismiss(DialogInterface dialog) {
        DialogInterface.OnDismissListener mDismissListener;
        Intrinsics.j(dialog, "dialog");
        super.onDismiss(dialog);
        TdDialogController.Params params = getParams();
        if (params == null || (mDismissListener = params.getMDismissListener()) == null) {
            return;
        }
        mDismissListener.onDismiss(dialog);
    }

    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.j(outState, "outState");
        outState.putBoolean("allow_recreate", this.allowRecreate);
        outState.putParcelable("params", getParams());
        super.onSaveInstanceState(outState);
    }

    public final void x3(int witch, boolean enabled) {
        D3().t0(new Pair<>(Integer.valueOf(witch), Boolean.valueOf(enabled)));
    }

    public final void y3() {
        try {
            Dialog dialog = getDialog();
            if (dialog != null) {
                dialog.cancel();
            }
        } catch (Exception e) {
            String.valueOf(e);
        }
    }
}
