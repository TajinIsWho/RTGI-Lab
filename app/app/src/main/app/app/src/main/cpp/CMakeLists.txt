cmake_minimum_required(VERSION 3.22.1)

project(rtgi)

add_library(
    rtgi
    SHARED
    native-lib.cpp
)

find_library(
    log-lib
    log
)

find_library(
    android-lib
    android
)

target_link_libraries(
    rtgi
    ${log-lib}
    ${android-lib}
)

target_compile_features(rtgi PRIVATE cxx_std_17)
