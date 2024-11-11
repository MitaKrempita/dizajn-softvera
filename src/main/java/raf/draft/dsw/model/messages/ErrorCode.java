package raf.draft.dsw.model.messages;

public enum ErrorCode {

    // .../controller/actions/messagegenerator/ErrorMessageChecker -> checkErrorMessage switch case

    NAME_CANNOT_BE_EMPTY,
    NAME_CANNOT_BE_CHANGED,



    FILE_NOT_FOUND,
    FILE_EMPTY,
    FILE_TYPE_UNKNOWN,
    FILE_SIZE_ERROR,

    FILE_PATH_MISSING,
    FILE_PATH_UNAUTHORIZED,

    NODE_CANNOT_HAVE_SAME_NAME_AND_PATH,
    NODE_CANNOT_BE_DELETED,
    NODE_CANNOT_BE_EMPTY,

    UNKNOWN_TYPE,

    MISSING_IMAGE,

    // TO WARNING
    PROJECT_EXPLORER_UNSELECTED,
    PROJECT_UNSELECTED,
    BUILDING_UNSELECTED,




}
