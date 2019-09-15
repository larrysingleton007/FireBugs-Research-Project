@Override
public boolean visit(FieldDeclaration fieldDecl) {
    incFieldCounter();
    return true;
}

@Override
public boolean visit(MethodDeclaration methodDecl) {

    if (methodDecl.getBody() == null || methodDecl.getLength() == 0) {
        return false;
    }

    // guard against Anonymous Types
    try {
        // Used to exclude method declarations in an interface class
        TypeDeclaration parentTypeDecl = 
			(TypeDeclaration) methodDecl.getParent();
        if (parentTypeDecl.isInterface()) {
            return false;
        }

    } catch (Exception e) {
        // Do nothing
    }

    incMethodCounter();
    return true;
}

@Override
public boolean visit(TypeDeclaration typeDecl) {
    incClassCounter();
    return true;
}
