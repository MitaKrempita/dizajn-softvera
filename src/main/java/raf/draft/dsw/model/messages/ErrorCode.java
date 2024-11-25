package raf.draft.dsw.model.messages;

public enum ErrorCode {

    // .../controller/actions/messagegenerator/ErrorMessageChecker -> checkErrorMessage switch case

    NAME_CANNOT_BE_EMPTY,
    NAME_CANNOT_BE_CHANGED,
    NAME_CANNOT_BE_PROJECT_EXPLORER,

    NODE_CANNOT_HAVE_SAME_NAME_AND_PATH,
    NODE_CANNOT_BE_DELETED,
    NODE_CANNOT_BE_EMPTY,
    NODE_CANNOT_BE_MOVED,

    FILE_NOT_FOUND,
    FILE_EMPTY,
    FILE_TYPE_UNKNOWN,
    FILE_SIZE_ERROR,

    FILE_PATH_MISSING,
    FILE_PATH_UNAUTHORIZED,


    UNKNOWN_TYPE,

    MISSING_IMAGE,





}
