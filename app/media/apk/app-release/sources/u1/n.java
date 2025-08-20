package u1;

import java.util.concurrent.ExecutionException;
/* loaded from: classes.dex */
public final /* synthetic */ class n implements r {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3066a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ f1.i f3067b;
    public final /* synthetic */ f1.i c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f3068d;

    public /* synthetic */ n(f1.i iVar, f1.i iVar2, int i5, int i6) {
        this.f3066a = i6;
        this.f3067b = iVar;
        this.c = iVar2;
        this.f3068d = i5;
    }

    @Override // u1.r
    public final void a(Object obj, j0 j0Var) {
        boolean z5;
        j0 j0Var2;
        int i5 = this.f3066a;
        int i6 = this.f3068d;
        f1.i iVar = this.f3067b;
        f1.i iVar2 = this.c;
        switch (i5) {
            case 0:
                q qVar = (q) obj;
                if (j0Var != null) {
                    iVar.a(j0Var);
                    return;
                }
                try {
                    ((r0) x4.x.a(iVar2.f1234a)).remove();
                    a2.g gVar = qVar.c;
                    if (gVar != null) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    j1 j1Var = qVar.f3083d;
                    if (!z5 && j1Var.f3047b) {
                        j0Var2 = new j0("Failed to get document because the client is offline.", i0.f3040m);
                    } else if (gVar != null && j1Var.f3047b && i6 == 2) {
                        j0Var2 = new j0("Failed to get document from server. (However, this document does exist in the local cache. Run again without setting source to SERVER to retrieve the cached document.)", i0.f3040m);
                    } else {
                        iVar.b(qVar);
                        return;
                    }
                    iVar.a(j0Var2);
                    return;
                } catch (InterruptedException e6) {
                    Thread.currentThread().interrupt();
                    AssertionError assertionError = new AssertionError("INTERNAL ASSERTION FAILED: " + String.format("Failed to register a listener for a single document", new Object[0]));
                    assertionError.initCause(e6);
                    throw assertionError;
                } catch (ExecutionException e7) {
                    AssertionError assertionError2 = new AssertionError("INTERNAL ASSERTION FAILED: " + String.format("Failed to register a listener for a single document", new Object[0]));
                    assertionError2.initCause(e7);
                    throw assertionError2;
                }
            default:
                g1 g1Var = (g1) obj;
                if (j0Var != null) {
                    iVar.a(j0Var);
                    return;
                }
                try {
                    ((r0) x4.x.a(iVar2.f1234a)).remove();
                    if (g1Var.f3025h.f3047b && i6 == 2) {
                        iVar.a(new j0("Failed to get documents from server. (However, these documents may exist in the local cache. Run again without setting source to SERVER to retrieve the cached documents.)", i0.f3040m));
                    } else {
                        iVar.b(g1Var);
                    }
                    return;
                } catch (InterruptedException e8) {
                    Thread.currentThread().interrupt();
                    AssertionError assertionError3 = new AssertionError("INTERNAL ASSERTION FAILED: " + String.format("Failed to register a listener for a query result", new Object[0]));
                    assertionError3.initCause(e8);
                    throw assertionError3;
                } catch (ExecutionException e9) {
                    AssertionError assertionError4 = new AssertionError("INTERNAL ASSERTION FAILED: " + String.format("Failed to register a listener for a query result", new Object[0]));
                    assertionError4.initCause(e9);
                    throw assertionError4;
                }
        }
    }
}
